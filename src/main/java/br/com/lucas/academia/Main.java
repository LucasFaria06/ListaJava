package br.com.lucas.academia;

import java.util.ArrayList;
import java.util.Scanner;

// Exercicio 18 – Academia da Fernanda
public class Main {

    public static void main(String[] args) {
        ArrayList<Aluno> alunos = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n=== Academia da Fernanda ===");
            System.out.println("Alunos: " + Aluno.totalAlunos + "/" + Aluno.MAX_ALUNOS);
            System.out.println("1) Matricular aluno");
            System.out.println("2) Listar alunos");
            System.out.println("3) Total de alunos");
            System.out.println("4) Sair");
            System.out.print("Opcao: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    if (Aluno.totalAlunos >= Aluno.MAX_ALUNOS) {
                        System.out.println("Academia cheia! Limite de " + Aluno.MAX_ALUNOS + " alunos atingido.");
                        break;
                    }
                    System.out.print("Nome: ");
                    String nome = sc.nextLine();
                    System.out.print("Idade: ");
                    int idade = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Plano (mensal/anual): ");
                    String plano = sc.nextLine();
                    alunos.add(new Aluno(nome, idade, plano));
                    System.out.println("Aluno matriculado!");
                    break;

                case 2:
                    if (alunos.isEmpty()) {
                        System.out.println("Nenhum aluno matriculado.");
                    } else {
                        for (Aluno a : alunos) a.exibir();
                    }
                    break;

                case 3:
                    System.out.println("Total de alunos: " + Aluno.totalAlunos);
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
