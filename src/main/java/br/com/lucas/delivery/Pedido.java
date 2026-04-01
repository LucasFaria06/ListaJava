package br.com.lucas.delivery;

// Exercicio 20 – representa um pedido de marmita
public class Pedido {

    static int totalPedidos = 0;

    private String nomeCliente;
    private Marmita marmita;

    public Pedido(String nomeCliente, Marmita marmita) {
        this.nomeCliente = nomeCliente;
        this.marmita     = marmita;
        totalPedidos++;
    }

    public void exibir() {
        System.out.printf("Cliente: %-15s | %s | R$ %.2f%n",
                nomeCliente, marmita.getDescricao(), marmita.getPreco());
    }

    // Método com retorno: devolve o valor do pedido para cálculo do total
    public double getValor() {
        return marmita.getPreco();
    }

    public String getNomeCliente() { return nomeCliente; }
    public Marmita getMarmita()    { return marmita; }
}
