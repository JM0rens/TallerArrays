package Arreglos;
import java.util.Scanner;
public class Exercise4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        boolean[] terminaEnCuatro = new boolean[10];
        int contador = 0;

        System.out.println("Ingrese 10 números:");

        // Leer y verificar simultáneamente
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
            terminaEnCuatro[i] = verificarTerminacionCuatro(numeros[i]);
            if (terminaEnCuatro[i]) contador++;
        }

        // Mostrar resultados
        mostrarResultadosDetallados(numeros, terminaEnCuatro, contador);
        scanner.close();
    }

    public static boolean verificarTerminacionCuatro(int numero) {
        // Conversión a String para método alternativo
        String numStr = String.valueOf(Math.abs(numero));
        return numStr.charAt(numStr.length() - 1) == '4';
    }

    public static void mostrarResultadosDetallados(int[] nums, boolean[] marcas, int total) {
        System.out.println("\n" + "═".repeat(50));
        System.out.println("            RESULTADOS DE BÚSQUEDA");
        System.out.println("═".repeat(50));

        if (total == 0) {
            System.out.println("No se encontraron números terminados en 4");
            return;
        }

        System.out.println("Se encontraron " + total + " número(s) que terminan en 4:");
        System.out.println("-".repeat(50));

        for (int i = 0; i < nums.length; i++) {
            if (marcas[i]) {
                System.out.printf("Posicion: %d | Valor: %d\n", i, nums[i]);
            }
        }
        System.out.println("-".repeat(50));
        System.out.printf("Porcentaje: %.1f%% del total\n", (total * 100 / nums.length));
    }
}

