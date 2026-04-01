package br.com.lucas.delivery;

import java.util.ArrayList;
import java.util.Scanner;

// Exercicio 20 – Delivery da Camila
public class Main {

    public static void main(String[] args) {
        ArrayList<Marmita> cardapio = new ArrayList<>();
        ArrayList<Pedido>  pedidos  = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcao;

        // Cardápio inicial de exemplo
        cardapio.add(new Marmita("Frango grelhado com arroz", 'P'));
        cardapio.add(new Marmita("Picanha com batata frita",  'G'));
        cardapio.add(new Marmita("Legumes com quinoa",        'M'));

        do {
            System.out.println("\n=== Delivery da Camila ===");
            System.out.println("1) Cadastrar marmita no cardapio");
            System.out.println("2) Registrar pedido");
            System.out.println("3) Listar pedidos do dia");
            System.out.println("4) Total de pedidos e valor total");
            System.out.println("5) Sair");
            System.out.print("Opcao: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Descricao: ");
                    String desc = sc.nextLine();
                    System.out.print("Tamanho (P/M/G): ");
                    char tam = sc.nextLine().toUpperCase().charAt(0);
                    cardapio.add(new Marmita(desc, tam));
                    System.out.println("Marmita cadastrada!");
                    break;

                case 2:
                    System.out.println("--- Cardapio ---");
                    System.out.printf("  P = R$%.2f | M = R$%.2f | G = R$%.2f%n",
                            Marmita.PRECO_P, Marmita.PRECO_M, Marmita.PRECO_G);
                    for (int i = 0; i < cardapio.size(); i++) {
                        System.out.print((i + 1) + ") ");
                        cardapio.get(i).exibir();
                    }
                    System.out.print("Escolha o numero da marmita: ");
                    int idx = sc.nextInt() - 1;
                    sc.nextLine();
                    if (idx < 0 || idx >= cardapio.size()) {
                        System.out.println("Opcao invalida.");
                        break;
                    }
                    System.out.print("Seu nome: ");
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
                    double totalVendido = 0;
                    for (Pedido p : pedidos) totalVendido += p.getValor();
                    System.out.println("Total de pedidos: " + Pedido.totalPedidos);
                    System.out.printf("Valor total vendido: R$ %.2f%n", totalVendido);
                    break;

                case 5:
                    System.out.println("Bom descanso, Camila!");
                    break;

                default:
                    System.out.println("Opcao invalida.");
            }
        } while (opcao != 5);

        sc.close();
    }
}
