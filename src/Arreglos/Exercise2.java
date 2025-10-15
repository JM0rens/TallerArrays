package Arreglos;
import java.util.Scanner;
public class Exercise2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] datos = new int[10];

        System.out.println("Ingrese 10 números enteros:");
        for (int i = 0; i < 10; i++) {
            System.out.printf("Valor %d: ", i + 1);
            datos[i] = scanner.nextInt();
        }

        // Buscar desde el final hacia el inicio (última ocurrencia del mayor primo)
        int mayorPrimo = -1;
        int posicion = -1;

        for (int i = datos.length - 1; i >= 0; i--) {
            if (esPrimo(datos[i])) {
                if (mayorPrimo == -1 || datos[i] >= mayorPrimo) {
                    mayorPrimo = datos[i];
                    posicion = i;
                }
            }
        }

        // Mostrar resultados
        System.out.println("\n" + "=".repeat(50));
        if (posicion != -1) {
            System.out.println("✓ MAYOR NÚMERO PRIMO ENCONTRADO");
            System.out.println("  Número: " + mayorPrimo);
            System.out.println("  Posición: " + posicion);
            System.out.println("  (última ocurrencia del mayor primo)");
        } else {
            System.out.println("✗ No se detectaron números primos");
        }
        System.out.println("=".repeat(50));

        scanner.close();
    }

    static boolean esPrimo(int num) {
        if (num < 2) return false;
        if (num == 2 || num == 3) return true;
        if (num % 2 == 0 || num % 3 == 0) return false;

        for (int i = 5; i * i <= num; i += 6) {
            if (num % i == 0 || num % (i + 2) == 0) return false;
        }
        return true;
    }
}
