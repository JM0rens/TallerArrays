package Arreglos;
import java.util.Scanner;
public class Exercise3 {
    public static void main(String[] args) {
        int[] numerosPrimos = generarPrimosEnRango(100, 300, 10);

        System.out.println("=== NÚMEROS PRIMOS ENTRE 100 Y 300 ===");
        for (int i = 0; i < numerosPrimos.length; i++) {
            System.out.printf("Posición [%d]: %d\n", i, numerosPrimos[i]);
        }

        System.out.println("\nResumen:");
        System.out.println("Cantidad: " + numerosPrimos.length + " números primos");
        System.out.println("Rango: 100 - 300");
    }

    public static int[] generarPrimosEnRango(int inicio, int fin, int cantidad) {
        int[] primos = new int[cantidad];
        int encontrados = 0;
        int actual = inicio;

        while (encontrados < cantidad && actual <= fin) {
            if (esPrimoOptimizado(actual)) {
                primos[encontrados] = actual;
                encontrados++;
            }
            actual++;
        }

        return primos;
    }

    public static boolean esPrimoOptimizado(int n) {
        if (n < 2) return false;
        if (n == 2 || n == 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;

        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) return false;
        }
        return true;
    }
}
