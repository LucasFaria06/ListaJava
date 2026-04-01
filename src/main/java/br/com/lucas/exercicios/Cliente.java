package br.com.lucas.exercicios;

// Exercicio 14 – Classe Cliente com sobrecarga de construtores
public class Cliente {

    // Exercicio 14d – contador estático de instâncias
    static int totalClientes = 0;

    private String nome;
    private String email;
    private String telefone;

    // Exercicio 14a – Construtor 1: todos os dados
    public Cliente(String nome, String email, String telefone) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        totalClientes++;
    }

    // Exercicio 14b – Construtor 2: sem telefone
    public Cliente(String nome, String email) {
        this(nome, email, "Não informado");
    }

    // Exercicio 14c – Construtor 3: só nome
    public Cliente(String nome) {
        this(nome, "Não informado", "Não informado");
    }

    public void exibir() {
        System.out.println("Nome: " + nome + " | Email: " + email + " | Telefone: " + telefone);
    }

    public String getNome()      { return nome; }
    public void setNome(String nome)          { this.nome = nome; }

    public String getEmail()     { return email; }
    public void setEmail(String email)        { this.email = email; }

    public String getTelefone()  { return telefone; }
    public void setTelefone(String telefone)  { this.telefone = telefone; }
}
