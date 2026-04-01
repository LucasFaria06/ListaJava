package br.com.lucas.estacionamento;

import java.util.Scanner;

// Exercicio 17 – O Estacionamento do Carlão
public class Main {

    public static void main(String[] args) {
        Estacionamento est = new Estacionamento();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== Estacionamento do Carlao ===");
            System.out.println("Vagas: " + est.vagasOcupadas() + " ocupadas | "
                    + est.vagasLivres() + " livres (max " + Estacionamento.MAX_VAGAS + ")");
            System.out.println("1) Registrar entrada");
            System.out.println("2) Registrar saida");
            System.out.println("3) Listar carros");
            System.out.println("4) Sair");
            System.out.print("Opcao: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Placa: ");
                    String placa = sc.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();
                    est.entrar(placa, modelo);
                    break;
                case 2:
                    System.out.print("Placa para saida: ");
                    est.sair(sc.nextLine());
                    break;
                case 3:
                    est.listar();
                    break;
                case 4:
                    System.out.println("Fechando sistema.");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        } while (opcao != 4);

        sc.close();
    }
}
