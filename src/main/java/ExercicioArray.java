import java.util.Scanner;

public class ExercicioArray {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int[] numeros = new int[10];
    int maior = Integer.MIN_VALUE;
    int menor = Integer.MAX_VALUE;
    int soma = 0;
    int tamanho = numeros.length;

    for (int i = 0; i < tamanho; i++) {
        System.out.print("Digite um numero: ");
        numeros[i] = sc.nextInt();
        soma += numeros[i];

        if (numeros[i] > maior) {
            maior = numeros[i];
        }
        if (numeros[i] < menor) {
            menor = numeros[i];
        }
    }

    double media = soma/tamanho;

    System.out.println("Maior numero: " + maior);
    System.out.println("Menor numero: " + menor);
    System.out.println("Soma: " + soma);
    System.out.println("Media: " + media);

    }
}
