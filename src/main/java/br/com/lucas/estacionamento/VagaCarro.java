package br.com.lucas.estacionamento;

// Exercicio 17 – representa um carro estacionado em uma vaga
public class VagaCarro {

    private String placa;
    private String modelo;

    public VagaCarro(String placa, String modelo) {
        this.placa  = placa;
        this.modelo = modelo;
    }

    public void exibir() {
        System.out.println("Placa: " + placa + " | Modelo: " + modelo);
    }

    public String getPlaca()  { return placa; }
    public String getModelo() { return modelo; }
}
