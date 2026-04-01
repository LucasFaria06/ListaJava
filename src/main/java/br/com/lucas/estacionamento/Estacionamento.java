package br.com.lucas.estacionamento;

import java.util.ArrayList;

// Exercicio 17 – O Estacionamento do Carlão
public class Estacionamento {

    // final: número máximo de vagas nunca muda
    static final int MAX_VAGAS = 20;

    // lista de carros atualmente estacionados
    private ArrayList<VagaCarro> carros = new ArrayList<>();

    public boolean entrar(String placa, String modelo) {
        if (carros.size() >= MAX_VAGAS) {
            System.out.println("Estacionamento lotado! Maximo de " + MAX_VAGAS + " vagas.");
            return false;
        }
        carros.add(new VagaCarro(placa, modelo));
        System.out.println("Carro " + placa + " entrou. Vagas ocupadas: " + vagasOcupadas());
        return true;
    }

    public boolean sair(String placa) {
        for (VagaCarro v : carros) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                carros.remove(v);
                System.out.println("Carro " + placa + " saiu. Vagas livres: " + vagasLivres());
                return true;
            }
        }
        System.out.println("Placa " + placa + " nao encontrada.");
        return false;
    }

    public void listar() {
        if (carros.isEmpty()) {
            System.out.println("Estacionamento vazio.");
            return;
        }
        for (VagaCarro v : carros) v.exibir();
    }

    // static: pertence à classe; o valor máximo é fixo para qualquer instância
    public int vagasOcupadas() { return carros.size(); }
    public int vagasLivres()   { return MAX_VAGAS - carros.size(); }
}
