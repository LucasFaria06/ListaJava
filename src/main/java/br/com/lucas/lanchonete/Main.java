package br.com.lucas.lanchonete;

import java.util.ArrayList;
import java.util.Scanner;

// Exercicio 16 – A Lanchonete do Seu Jorge
public class Main {

    public static void main(String[] args) {
        ArrayList<Lanche> cardapio = new ArrayList<>();
        ArrayList<Pedido> pedidos  = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== Lanchonete do Seu Jorge ===");
            System.out.println("1) Cadastrar lanche no cardapio");
            System.out.println("2) Registrar pedido");
            System.out.println("3) Listar pedidos do dia");
            System.out.println("4) Total de pedidos");
            System.out.println("5) Sair");
            System.out.print("Opcao: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do lanche: ");
                    String nome = sc.nextLine();
                    System.out.print("Preco: ");
                    double preco = sc.nextDouble();
                    sc.nextLine();
                    cardapio.add(new Lanche(nome, preco));
                    System.out.println("Lanche cadastrado!");
                    break;

                case 2:
                    if (cardapio.isEmpty()) {
                        System.out.println("Cardapio vazio. Cadastre lanches primeiro.");
                        break;
                    }
                    System.out.println("--- Cardapio ---");
                    for (int i = 0; i < cardapio.size(); i++) {
                        System.out.print((i + 1) + ") ");
                        cardapio.get(i).exibir();
                    }
                    System.out.print("Escolha o numero do lanche: ");
                    int idx = sc.nextInt() - 1;
                    sc.nextLine();
                    if (idx < 0 || idx >= cardapio.size()) {
                        System.out.println("Opcao invalida.");
                        break;
                    }
                    System.out.print("Nome do cliente: ");
                    String cliente = sc.nextLine();
                    pedidos.add(new Pedido(cliente, cardapio.get(idx)));
                    System.out.println("Pedido registrado!");
                    break;

                case 3:
                    if (pedidos.isEmpty()) {
                        System.out.println("Nenhum pedido hoje.");
                    } else {
                        for (Pedido p : pedidos) p.exibir();
                    }
                    break;

                case 4:
                    System.out.println("Total de pedidos no dia: " + Pedido.totalPedidos);
                    break;

                case 5:
                    System.out.println("Ate amanha, Seu Jorge!");
                    break;

                default:
                    System.out.println("Opcao invalida.");
            }
        } while (opcao != 5);

        sc.close();
    }
}
