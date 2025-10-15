package Arreglos;
import java.util.Scanner;
public class Exercise9 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];

        System.out.println("Ingrese 10 números enteros:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        System.out.println("\nSecuencias generadas:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Número " + numeros[i] + " (" + numeros[i] + " elementos): ");
            for (int j = 1; j <= numeros[i]; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        scanner.close();
    }
}

