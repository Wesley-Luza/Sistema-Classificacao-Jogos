package org.example.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Criando conexão entre banco de dados com projeto em JAVA
public class Conexao {
    public static final String URL = "URL DO SEU BANCO";
    public static final String USUARIO = "SEU USUARIO AQUI";
    public static final String SENHA = "SUA SENHA AQUI";

    // Retorna URL USUARIO E SENHA do BD criado
    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}
