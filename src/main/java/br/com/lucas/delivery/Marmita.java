package br.com.lucas.delivery;

// Exercicio 20 – Delivery da Camila
public class Marmita {

    // Preços fixos por tamanho (final: nunca mudam)
    static final double PRECO_P = 18.00;
    static final double PRECO_M = 25.00;
    static final double PRECO_G = 32.00;

    private String descricao;
    private char tamanho; // 'P', 'M' ou 'G'

    public Marmita(String descricao, char tamanho) {
        this.descricao = descricao;
        setTamanho(tamanho);
    }

    // Retorna o preço baseado no tamanho escolhido
    public double getPreco() {
        switch (tamanho) {
            case 'P': return PRECO_P;
            case 'M': return PRECO_M;
            case 'G': return PRECO_G;
            default:  return 0;
        }
    }

    public void exibir() {
        System.out.printf("[%c] %-30s R$ %.2f%n", tamanho, descricao, getPreco());
    }

    public String getDescricao() { return descricao; }
    public char getTamanho()     { return tamanho; }

    public void setTamanho(char tamanho) {
        char t = Character.toUpperCase(tamanho);
        if (t == 'P' || t == 'M' || t == 'G') {
            this.tamanho = t;
        } else {
            System.out.println("Erro: tamanho invalido. Use P, M ou G.");
            this.tamanho = 'P'; // padrão seguro
        }
    }
}
