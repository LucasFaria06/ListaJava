package br.com.lucas.lanchonete;

// Exercicio 16 – Lanchonete do Seu Jorge
public class Lanche {

    private String nome;
    private double preco;

    public Lanche(String nome, double preco) {
        this.nome = nome;
        setPreco(preco);
    }

    public void exibir() {
        System.out.printf("%-20s R$ %.2f%n", nome, preco);
    }

    public String getNome()  { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getPreco() { return preco; }

    // Validação: preço nunca pode ser negativo
    public void setPreco(double preco) {
        if (preco < 0) {
            System.out.println("Erro: preco nao pode ser negativo. Lanche nao atualizado.");
        } else {
            this.preco = preco;
        }
    }
}
