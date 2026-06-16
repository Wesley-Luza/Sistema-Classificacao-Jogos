package org.example.model;

// Criando classe genero, que será integrado em Jogos, tendo o botão para selecionar um
public class Genero {
    public int id;
    public String nome;

    // Construtor
    public Genero() {}

    // Chamando Genero sem ID primeiro, para nao gerar conflito com BD
    public Genero(String nome) {
        this.nome = nome;
    }

    // Chamando Genero com todas as infos
    public Genero(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    // Criando Override para chamar nome do genero ao invés de endereço de memória
    @Override
    public String toString() {
        return nome;
    }

    // Getter de Genero
    public int getId() { return id; }
    public String getNome() { return nome; }

    // Setter de Genero
    public void setId(int id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
}
