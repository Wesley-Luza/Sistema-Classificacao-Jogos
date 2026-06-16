package org.example.dao;

import org.example.db.Conexao;
import org.example.model.Genero;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Criando classe generoDAO, que vai listar as funcionalidades de genero de jogo dentro da telaJogos
public class GeneroDAO {

    // Listar todos os gêneros
    public List<Genero> listar() {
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

    // Inserir novo gênero
    public void inserir(Genero g) {
        String sql = "INSERT INTO genero (nome) VALUES (?)";
        try (Connection con = Conexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, g.getNome());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Atualizar gênero existente
    public void atualizar(Genero g) {
        String sql = "UPDATE genero SET nome = ? WHERE id = ?";
        try (Connection con = Conexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setString(1, g.getNome());
            stmt.setInt(2, g.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Deletar gênero
    public void deletar(int id) {
        String sql = "DELETE FROM genero WHERE id = ?";
        try (Connection con = Conexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}