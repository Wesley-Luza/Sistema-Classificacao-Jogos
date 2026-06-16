package org.example.model;

// Criando classe Usuario
public class Usuario {
    private int id;
    private String username;
    private String senha;
    private boolean admin;

    // Construtor
    public Usuario() {}

    // Chamando Usuario sem ID antes para funcionar corretamente com BD
    public Usuario(String username, String senha, boolean admin) {
        this.username = username;
        this.senha = senha;
        this.admin = admin;
    }

    // Chamando Usuario com ID para obter todas infos
    public Usuario(int id, String username, String senha, boolean admin) {
        this.id = id;
        this.username = username;
        this.senha = senha;
        this.admin = admin;
    }

    // Getter de Usuario
    public int getId() { return id; }
    public String getUsername() { return username; }
    public String getSenha() { return senha; }
    public boolean isAdmin() { return admin; }

    // Setter de Usuario
    public void setId(int id) { this.id = id; }
    public void setUsername(String username) { this.username = username; }
    public void setSenha(String senha) { this.senha = senha; }
    public void setAdmin(boolean admin) { this.admin = admin; }
}
