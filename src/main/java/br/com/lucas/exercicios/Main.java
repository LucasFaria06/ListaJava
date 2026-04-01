package br.com.lucas.exercicios;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        // ---- Exercicio 1 – Classe e objeto ----
        System.out.println("=== Exercicio 1 ===");
        Carro carro1 = new Carro();
        carro1.marca  = ""; // ainda sem encapsulamento neste exercício conceitual
        // Na prática rodamos já com encapsulamento; os atributos são private.
        // Abaixo usamos o construtor parametrizado (introduzido no ex 5) para mostrar saída.
        Carro ex1a = new Carro("Toyota", "Corolla", 2022);
        Carro ex1b = new Carro("Honda", "Civic", 2019);
        System.out.println(ex1a.getMarca() + " " + ex1a.getModelo() + " " + ex1a.getAno());
        System.out.println(ex1b.getMarca() + " " + ex1b.getModelo() + " " + ex1b.getAno());

        // ---- Exercicio 2 – void vs retorno ----
        System.out.println("\n=== Exercicio 2 ===");
        ex1a.exibir();   // void – só executa ação, não devolve nada
        int idade = ex1a.idadeDoCarro(); // com retorno – devolve int ao chamador
        System.out.println("Idade do carro: " + idade + " anos");
        // exibir() → void: apenas imprime, sem devolver valor
        // idadeDoCarro() → int: devolve valor utilizável em expressões

        // ---- Exercicio 3 – ArrayList e for-each ----
        System.out.println("\n=== Exercicio 3 ===");
        ArrayList<Carro> lista = new ArrayList<>();
        lista.add(new Carro("Ford", "Ka", 2018));
        lista.add(new Carro("VW", "Gol", 2020));
        lista.add(new Carro("Fiat", "Argo", 2023));
        for (Carro c : lista) {
            c.exibir();
        }

        // ---- Exercicio 4 – Encapsulamento (validação de ano) ----
        System.out.println("\n=== Exercicio 4 ===");
        Carro ex4 = new Carro();
        ex4.setMarca("Chevrolet");
        ex4.setModelo("Onix");
        ex4.setAno(2021);   // válido
        ex4.setAno(1800);   // inválido – imprime erro, não altera
        ex4.exibir();

        // ---- Exercicio 5 – Construtor parametrizado (já usado acima) ----
        System.out.println("\n=== Exercicio 5 ===");
        Carro ex5 = new Carro("Renault", "Kwid", 2024);
        ex5.exibir();
        // Vantagem: objeto já nasce com estado válido, sem necessidade de múltiplos setters.

        // ---- Exercicio 6 – Sobrecarga de construtor ----
        System.out.println("\n=== Exercicio 6 ===");
        Carro comDados  = new Carro("BMW", "X1", 2025);
        Carro semDados  = new Carro();
        comDados.exibir();
        semDados.exibir();
        // Construtor parametrizado: exige dados; construtor vazio: usa padrões.

        // ---- Exercicio 7 – static (atributo de classe) ----
        System.out.println("\n=== Exercicio 7 ===");
        new Carro("A", "A", 2000);
        new Carro("B", "B", 2001);
        new Carro("C", "C", 2002);
        // Todos os objetos criados até aqui já incrementaram totalCarros
        System.out.println("Total de carros: " + Carro.totalCarros);
        // Acessamos com Carro.totalCarros porque o atributo pertence à classe,
        // não a um objeto. Usar objeto.totalCarros funcionaria mas é enganoso.

        // ---- Exercicio 8 – static (método de classe) ----
        System.out.println("\n=== Exercicio 8 ===");
        Carro.imprimirTotal();
        // O método static não pode acessar 'modelo' porque modelo pertence a
        // uma instância específica e, sem objeto, não há 'this' disponível.

        // ---- Exercicio 9 – final ----
        System.out.println("\n=== Exercicio 9 ===");
        System.out.println("Ano do primeiro carro: " + Carro.ANO_PRIMEIRO_CARRO);
        // Tentativa de alterar causaria erro de compilação:
        // Carro.ANO_PRIMEIRO_CARRO = 1900; // ERRO: cannot assign a value to final variable
        // final em variável: impede reatribuição após inicialização (constante).

        // ---- Exercicio 10 – Escopo de variável ----
        System.out.println("\n=== Exercicio 10 ===");
        // Código original NÃO compila: x é declarado dentro do bloco if,
        // logo não existe no escopo do System.out.println externo.
        // Escopo = região do código onde a variável é válida/visível.
        int x; // declaramos fora do if para existir no escopo correto
        if (true) {
            x = 10;
        } else {
            x = 0; // necessário para garantir inicialização definida
        }
        System.out.println(x); // agora compila: x está no escopo do método

        // ---- Exercicio 11 – Referência vs valor (primitivo) ----
        System.out.println("\n=== Exercicio 11 ===");
        int a = 10;
        int b = a;
        b = 99;
        System.out.println("a = " + a); // 10 – não foi alterado
        System.out.println("b = " + b); // 99
        // Primitivos são copiados por valor (stack). Alterar b não afeta a
        // porque cada variável tem sua própria cópia do valor.

        // ---- Exercicio 12 – Referência vs valor (objeto) ----
        System.out.println("\n=== Exercicio 12 ===");
        Carro c1 = new Carro("Fiat", "Uno", 2020);
        Carro c2 = c1;           // c2 aponta para o MESMO objeto no heap
        c2.setModelo("Palio");
        System.out.println(c1.getModelo()); // Palio – c1 e c2 são a mesma referência
        System.out.println(c2.getModelo()); // Palio
        // c1 e c2 compartilham o mesmo endereço de memória (heap).
        // Diferença ex11 vs ex12:
        //   int (primitivo) → valor copiado na stack → independentes
        //   Carro (objeto)  → referência copiada     → apontam para o mesmo heap

        // ---- Exercicio 13 – Passagem de objeto para método ----
        System.out.println("\n=== Exercicio 13 ===");
        Carro meuCarro = new Carro("VW", "Gol", 2015);
        trocarModelo(meuCarro);
        System.out.println(meuCarro.getModelo()); // Fusca
        // O parâmetro c é uma cópia da REFERÊNCIA (aponta para o mesmo objeto).
        // Por isso alterações via c afetam o objeto original.

        // ---- Exercicio 14 – Sobrecarga de construtor (Cliente) ----
        System.out.println("\n=== Exercicio 14 ===");
        Cliente cl1 = new Cliente("Ana", "ana@email.com", "(41) 99999-0000");
        Cliente cl2 = new Cliente("Bruno", "bruno@email.com");
        Cliente cl3 = new Cliente("Carla");
        cl1.exibir();
        cl2.exibir();
        cl3.exibir();
        System.out.println("Total de clientes: " + Cliente.totalClientes);

        // ---- Exercicio 15 – Mini-sistema com menu ----
        System.out.println("\n=== Exercicio 15 ===");
        miniSistema();
    }

    // Exercicio 13 – método auxiliar
    public static void trocarModelo(Carro c) {
        c.setModelo("Fusca");
    }

    // Exercicio 15 – mini-sistema
    public static void miniSistema() {
        ArrayList<Carro> garagem = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("\n--- Menu ---");
            System.out.println("1) Cadastrar Carro");
            System.out.println("2) Listar todos");
            System.out.println("3) Total cadastrado");
            System.out.println("4) Sair");
            System.out.print("Opcao: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Marca: ");
                    String marca = sc.nextLine();
                    System.out.print("Modelo: ");
                    String modelo = sc.nextLine();
                    System.out.print("Ano: ");
                    int ano = sc.nextInt();
                    sc.nextLine();
                    garagem.add(new Carro(marca, modelo, ano));
                    System.out.println("Carro cadastrado!");
                    break;
                case 2:
                    if (garagem.isEmpty()) {
                        System.out.println("Nenhum carro cadastrado.");
                    } else {
                        for (Carro c : garagem) c.exibir();
                    }
                    break;
                case 3:
                    // Exercicio 15d – usa atributo static
                    System.out.println("Total de carros criados na sessao: " + Carro.totalCarros);
                    break;
                case 4:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opcao invalida.");
            }
        } while (opcao != 4);

        sc.close();
    }
}
