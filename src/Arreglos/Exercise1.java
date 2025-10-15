package Arreglos;
import java.util.Scanner;
public class Exercise1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];

        System.out.println("Ingrese 10 números:");

        // Lectura y búsqueda simultánea
        int mayor = Integer.MIN_VALUE;
        int posicionMayor = -1;

        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();

            // Verificar si es el mayor durante la lectura
            if (numeros[i] > mayor) {
                mayor = numeros[i];
                posicionMayor = i;
            }
        }

        // Mostrar resultados
        System.out.println("\n RESULTADOS ");
        for (int i = 0; i < numeros.length; i++) {
            String marca = (i == posicionMayor) ? " MAYOR" : "";
            System.out.println("Posición " + i + ": " + numeros[i] + marca);
        }
        System.out.println("\nEl mayor numero es " + mayor + "en la posicion" + posicionMayor);
        scanner.close();
    }
}
