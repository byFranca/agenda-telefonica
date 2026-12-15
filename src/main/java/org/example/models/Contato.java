package org.example.models;

public class Contato {

    private int id;
    private String nome;
    private String telefone;

    //vou criar dois construtores, pq ai eu só uso a sobrecarga

    //esse aqui fica para leitura apenas
    public Contato(int id, String nome, String telefone) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
    }


    public Contato(String nome, String telefone) {
        this.telefone = telefone;
        this.nome = nome;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public int getId(){
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }
}
