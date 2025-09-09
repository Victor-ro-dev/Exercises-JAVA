// src/main/java/AlunoCadastro.java
import java.util.Scanner;

class Aluno {
    String nome;
    int idade;
    double media;

    Aluno(String nome, int idade, double media) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome inválido");
        }
        if (idade < 0 || idade > 200) {
            throw new IllegalArgumentException("Idade inválida");
        }
        if (media < 0 || media > 10) {
            throw new IllegalArgumentException("Média inválida");
        }
        this.nome = nome;
        this.idade = idade;
        this.media = media;
    }

    void printar() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
        System.out.println("Média: " + media);
    }
}

public class AlunoCadastro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Aluno[] alunos = new Aluno[5];
        int qtd = 0;

        while (true) {
            System.out.println("\n1 - Cadastrar aluno");
            System.out.println("2 - Exibir todos os alunos");
            System.out.println("3 - Buscar aluno por nome");
            System.out.println("4 - Exibir média das notas");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                if (qtd < alunos.length) {
                    try {
                        System.out.print("Nome: ");
                        String nome = sc.nextLine();
                        System.out.print("Idade: ");
                        int idade = sc.nextInt();
                        System.out.print("Nota final: ");
                        double media = sc.nextDouble();
                        sc.nextLine();
                        alunos[qtd++] = new Aluno(nome, idade, media);
                        System.out.println("Aluno cadastrado!");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro: " + e.getMessage());
                        sc.nextLine(); // Limpa buffer caso erro
                    }
                } else {
                    System.out.println("Limite de alunos atingido.");
                }
            } else if (opcao == 2) {
                for (int i = 0; i < qtd; i++) {
                    alunos[i].printar();
                }
            } else if (opcao == 3) {
                System.out.print("Digite o nome do aluno: ");
                String busca = sc.nextLine();
                boolean encontrado = false;
                for (int i = 0; i < qtd; i++) {

                    if (alunos[i].nome.equalsIgnoreCase(busca)) {
                        alunos[i].printar();
                        encontrado = true;
                        break;
                    }
                }
                if (!encontrado) {
                    System.out.println("Aluno não encontrado.");
                }
            } else if (opcao == 4) {
                if (qtd == 0) {
                    System.out.println("Nenhum aluno cadastrado.");
                } else {
                    double soma = 0;
                    for (int i = 0; i < qtd; i++) {
                        soma += alunos[i].media;
                    }
                    System.out.println("Média das notas: " + (soma / qtd));
                }
            } else if (opcao == 5) {
                System.out.println("Saindo...");
                break;
            } else {
                System.out.println("Opção inválida.");
            }
        }
    }
}