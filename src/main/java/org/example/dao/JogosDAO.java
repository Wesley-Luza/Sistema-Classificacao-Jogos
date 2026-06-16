package org.example.dao;

import org.example.db.Conexao;
import org.example.model.Jogos;
import org.example.model.Genero;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Criando classe jogosDAO, que vai exibir os jogos dentro da telaJogos
public class JogosDAO {

    // Listar Todos
    public java.util.List<Jogos> listar() {
        java.util.List<Jogos> lista = new java.util.ArrayList<>();
        String sql =
                "SELECT j.id, j.nome, " +
                "g.id AS genero_id, g.nome AS genero_nome " +
                "FROM jogo j " +
                "INNER JOIN genero g ON j.genero_id = g.id " +
                "ORDER BY j.id";
        try (Connection con = Conexao.conectar();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Jogos j = new Jogos();
                j.setId(rs.getInt("id"));
                j.setNome(rs.getString("nome"));
                Genero g = new Genero();
                g.setId(rs.getInt("genero_id"));
                g.setNome(rs.getString("genero_nome"));

                j.setGenero(g);

                lista.add(j);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }

    // Inserir Jogo
    public void inserir(Jogos jogo) {
        try (Connection con = Conexao.conectar()) {
            String sql = "INSERT INTO jogo (nome, genero_id) VALUES (?, ?)";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, jogo.getNome());
            stmt.setInt(2, jogo.getGenero().getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Atualizar Jogo
    public void atualizar(Jogos jogo) {
        String sql = "UPDATE jogo SET nome = ?, genero_id = ? WHERE id = ?";
        try (Connection con = Conexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, jogo.getNome());
            stmt.setInt(2, jogo.getGenero().getId());
            stmt.setInt(3, jogo.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Deletar
    public void deletar(int id) {
        String sql = "DELETE FROM jogo WHERE id = ?";
        try (Connection con = Conexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Generos para escolha
    public List<Genero> listarGeneros() {
        List<Genero> lista = new ArrayList<>();
        String sql = "SELECT id, nome FROM genero ORDER BY nome";
        try (Connection con = Conexao.conectar();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Genero(rs.getInt("id"), rs.getString("nome")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
