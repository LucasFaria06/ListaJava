package br.com.lucas.lanchonete;

// Exercicio 16 – representa um pedido feito por um cliente
public class Pedido {

    static int totalPedidos = 0;

    private String nomeCliente;
    private Lanche lanche;

    public Pedido(String nomeCliente, Lanche lanche) {
        this.nomeCliente = nomeCliente;
        this.lanche = lanche;
        totalPedidos++;
    }

    public void exibir() {
        System.out.println("Cliente: " + nomeCliente
                + " | Lanche: " + lanche.getNome()
                + " | R$ " + String.format("%.2f", lanche.getPreco()));
    }

    public String getNomeCliente() { return nomeCliente; }
    public Lanche getLanche()      { return lanche; }
}
