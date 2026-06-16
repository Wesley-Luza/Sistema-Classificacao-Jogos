package org.example.dao;

import org.example.db.Conexao;
import org.example.model.Usuario;

import java.sql.*;

// Criando a classe UsuarioDAO, que serve para realizar a funcionalidade nas telas de inicio e criar novo usuário
public class UsuarioDAO {

    // Autenticando Usuarios (Serve somente para o login)
    public Usuario autenticar(String username, String senha) {
        String sql = "SELECT * FROM usuario WHERE username = ? AND senha = ?";
        try (Connection con = Conexao.conectar();
        PreparedStatement stmt = con.prepareStatement(sql)) {

        stmt.setString(1, username);
        stmt.setString(2, senha);
        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            Usuario u = new Usuario();
            u.setId(rs.getInt("id"));
            u.setUsername(rs.getString("username"));
            u.setSenha(rs.getString("senha"));
            u.setAdmin(rs.getBoolean("admin"));
            return u;
        }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Inserindo novo Usuario
    public void inserir(Usuario u) {
        String sql = "INSERT INTO usuario (username, senha, admin) VALUES (?, ?, ?)";
        try (Connection con = Conexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, u.getUsername());
            stmt.setString(2, u.getSenha());
            stmt.setBoolean(3, u.isAdmin());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Atualizar Usuario ja existente
    public void atualizar(Usuario u) {
        String sql = "UPDATE usuario SET username = ?, senha = ?, admin = ? WHERE id = ?";
        try (Connection con = Conexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setString(1, u.getUsername());
            stmt.setString(2, u.getSenha());
            stmt.setBoolean(3, u.isAdmin());
            stmt.setInt(4, u.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Apagar um Usuario existente
    public void deletar(int id) {
        String sql = "DELETE FROM usuario WHERE id = ?";
        try (Connection con = Conexao.conectar();
             PreparedStatement stmt = con.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Listar todos os Usuarios criados
    public java.util.List<Usuario> listar() {
        java.util.List<Usuario> lista = new java.util.ArrayList<>();
        String sql = "SELECT * FROM usuario ORDER BY id";
        try (Connection con = Conexao.conectar();
             Statement stmt = con.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setSenha(rs.getString("senha"));
                u.setAdmin(rs.getBoolean("admin"));
                lista.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return lista;
    }
}