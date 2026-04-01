package br.com.lucas.exercicios;

import java.util.ArrayList;

// Exercicio 1 – Classe Carro com atributos marca, modelo e ano
// Exercicio 4 – Encapsulamento: atributos private com getters e setters
// Exercicio 7 – static: contador de instâncias criadas
// Exercicio 9 – final: constante para o ano do primeiro carro
public class Carro {

    // Exercicio 9a – constante: valor fixo que nunca muda
    // final impede que o valor seja alterado após a atribuição
    static final int ANO_PRIMEIRO_CARRO = 1886;

    // Exercicio 7a – atributo de classe (shared entre todas as instâncias)
    // Exercicio 7d – acessamos com Carro.totalCarros porque totalCarros pertence
    // à CLASSE, não a um objeto específico. Atributo de instância existe por objeto;
    // atributo static existe uma única vez, compartilhado por todos os objetos.
    static int totalCarros = 0;

    // Exercicio 4a – private: só acessível dentro desta classe
    private String marca;
    private String modelo;
    private int ano;

    // Exercicio 6b – Construtor sem parâmetros (sobrecarga)
    // Exercicio 6c – diferença: o construtor sem parâmetros define valores padrão
    // automaticamente; o construtor parametrizado exige que quem cria o objeto
    // forneça os dados corretos na hora da criação.
    public Carro() {
        this.marca = "Desconhecido";
        this.modelo = "Desconhecido";
        this.ano = 0;
        totalCarros++; // Exercicio 7b
    }

    // Exercicio 5a – Construtor parametrizado
    // Exercicio 5c – vantagem: garante que o objeto já nasce com dados válidos,
    // evita esquecer de chamar algum setter e torna o código mais legível.
    public Carro(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        setAno(ano); // reutiliza a validação do setter
        totalCarros++; // Exercicio 7b
    }

    // Exercicio 2a – método void: só executa uma ação, não devolve valor
    public void exibir() {
        System.out.println("Marca: " + marca + " | Modelo: " + modelo + " | Ano: " + ano);
    }

    // Exercicio 2b – método com retorno: devolve um valor int ao chamador
    // exibir() só executa uma ação (imprime).
    // idadeDoCarro() devolve um valor que pode ser usado em expressões.
    public int idadeDoCarro() {
        return 2026 - ano;
    }

    // Exercicio 8a – método static: pertence à classe, não a instâncias
    public static void imprimirTotal() {
        // Exercicio 8b/8c – métodos static não podem acessar atributos de instância
        // porque são chamados sem um objeto específico — não existe um "this" aqui.
        // A linha abaixo causaria erro de compilação:
        // System.out.println(modelo); // ERRO: modelo é de instância
        System.out.println("Total de carros criados: " + totalCarros);
    }

    // ---- Getters e Setters (Exercicio 4b) ----

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public int getAno() { return ano; }

    // Exercicio 4c – validação no setter de ano
    // Exercicio 9b – usa a constante ANO_PRIMEIRO_CARRO no lugar do literal 1886
    public void setAno(int ano) {
        if (ano < ANO_PRIMEIRO_CARRO || ano > 2026) {
            System.out.println("Erro: ano inválido (" + ano + "). Deve ser entre "
                    + ANO_PRIMEIRO_CARRO + " e 2026.");
        } else {
            this.ano = ano;
        }
    }
}
