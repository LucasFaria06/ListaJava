package br.com.lucas.academia;

// Exercicio 18 – Academia da Fernanda
public class Aluno {

    // final: limite máximo imutável
    static final int MAX_ALUNOS = 50;

    // static: compartilhado por todos, conta quantos alunos existem
    static int totalAlunos = 0;

    private String nome;
    private int idade;
    private String plano; // "mensal" ou "anual"

    public Aluno(String nome, int idade, String plano) {
        this.nome  = nome;
        setIdade(idade);
        this.plano = plano;
        totalAlunos++;
    }

    public void exibir() {
        System.out.println("Nome: " + nome + " | Idade: " + idade + " | Plano: " + plano);
    }

    public String getNome()  { return nome; }
    public int getIdade()    { return idade; }
    public String getPlano() { return plano; }

    // Validação: idade mínima de 14 anos
    public void setIdade(int idade) {
        if (idade < 14) {
            System.out.println("Erro: idade minima e 14 anos.");
            this.idade = 14; // valor padrão seguro
        } else {
            this.idade = idade;
        }
    }
}
