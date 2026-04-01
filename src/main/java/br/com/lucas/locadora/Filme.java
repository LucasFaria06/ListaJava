package br.com.lucas.locadora;

// Exercicio 19 – Locadora do Marcos
public class Filme {

    // final: ano do primeiro filme da história (Lumière, 1895)
    static final int ANO_PRIMEIRO_FILME = 1895;

    static int totalFilmes = 0;

    private String titulo;
    private String genero;
    private int anoLancamento;

    public Filme(String titulo, String genero, int anoLancamento) {
        this.titulo  = titulo;
        this.genero  = genero;
        setAnoLancamento(anoLancamento);
        totalFilmes++;
    }

    public void exibir() {
        System.out.println("\"" + titulo + "\" (" + anoLancamento + ") | "
                + genero + " | " + classificar());
    }

    // Exercicio 19 – método com retorno que classifica o filme
    public String classificar() {
        return anoLancamento < 2000 ? "Classico" : "Recente";
    }

    public String getTitulo()       { return titulo; }
    public String getGenero()       { return genero; }
    public int getAnoLancamento()   { return anoLancamento; }

    // Validação com constante final
    public void setAnoLancamento(int ano) {
        if (ano < ANO_PRIMEIRO_FILME || ano > 2026) {
            System.out.println("Erro: ano invalido. Deve ser entre "
                    + ANO_PRIMEIRO_FILME + " e 2026.");
        } else {
            this.anoLancamento = ano;
        }
    }
}
