package Arreglos;
import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;

public class Exercise6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        int suma = 0;

        System.out.println("Ingrese 10 números:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
            suma += numeros[i];
        }

        int promedio = suma / 10;
        boolean existe = Arrays.stream(numeros).anyMatch(n -> n == promedio);
        System.out.println("\nPromedio calculado: " + promedio);
        if (existe) {
            System.out.println("el promedio esta en el arreglo");
        } else {
            System.out.println("el promedio no esta en el arreglo");
        }
    }
}
