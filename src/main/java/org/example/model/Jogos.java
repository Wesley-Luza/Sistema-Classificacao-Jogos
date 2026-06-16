package org.example.model;

// Criando classe jogos
public class Jogos {
    private int id;
    private String nome;
    private Genero genero;

    // Construtor
    public Jogos() {}

    // Chamando Jogos primeiro sem o ID, para nao gerar conflito com o BD
    public Jogos(String nome, Genero genero) {
        this.nome = nome;
        this.genero = genero;
    }

    // Chamando Jogos com todas as infos
    public Jogos(int id, String nome, Genero genero) {
        this.id = id;
        this.nome = nome;
        this.genero = genero;
    }

    // Getter
    public int getId() { return id; }
    public String getNome() { return nome; }
    public Genero getGenero() { return genero; }

    // Setter
    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setGenero(Genero genero) { this.genero = genero; }
}
