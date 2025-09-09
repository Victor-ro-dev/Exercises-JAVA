import java.util.Scanner;

public class Pares_impares {
    public static void main(String[] args){
        System.out.println("Iniciando exercicio...");
        Scanner sc = new Scanner(System.in);

        int pares = 0;
        int impares = 0;

        for (int i = 1; i <= 5; i++){
            System.out.print("Digite o valor " + i + "° valor: ");
            int valor = sc.nextInt();
            if (valor % 2 == 0){ // par
                pares++;
            } else { // impar
                impares++;
            }

            System.out.println("Quantidade de números pares: " + pares);
            System.out.println("Quantidade de números ímpares: " + impares);x
        }
    }
}
