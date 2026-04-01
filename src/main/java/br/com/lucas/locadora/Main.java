package br.com.lucas.locadora;

import java.util.ArrayList;
import java.util.Scanner;

// Exercicio 19 – Locadora do Marcos
public class Main {

    public static void main(String[] args) {
        ArrayList<Filme> acervo = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== Locadora do Marcos ===");
            System.out.println("1) Cadastrar filme");
            System.out.println("2) Listar acervo");
            System.out.println("3) Total de filmes");
            System.out.println("4) Sair");
            System.out.print("Opcao: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Titulo: ");
                    String titulo = sc.nextLine();
                    System.out.print("Genero: ");
                    String genero = sc.nextLine();
                    System.out.print("Ano de lancamento: ");
                    int ano = sc.nextInt();
                    sc.nextLine();
                    acervo.add(new Filme(titulo, genero, ano));
                    System.out.println("Filme cadastrado!");
                    break;

                case 2:
                    if (acervo.isEmpty()) {
                        System.out.println("Acervo vazio.");
                    } else {
                        for (Filme f : acervo) f.exibir();
                    }
                    break;

                case 3:
                    System.out.println("Total de filmes: " + Filme.totalFilmes);
                    break;

                case 4:
                    System.out.println("Ate logo!");
                    break;

                default:
                    System.out.println("Opcao invalida.");
            }
        } while (opcao != 4);

        sc.close();
    }
}
