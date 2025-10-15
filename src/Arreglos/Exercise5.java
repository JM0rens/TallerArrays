package Arreglos;
import java.util.Scanner;
public class Exercise5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];

        System.out.println("Ingrese 10 números enteros:");
        for (int i = 0; i < 10; i++) {
            System.out.printf("Número %d: ", i + 1);
            numeros[i] = scanner.nextInt();
        }

        // Paso 1: Encontrar el mayor
        int mayor = encontrarMaximo(numeros);

        // Paso 2: Contar repeticiones
        int repeticiones = contarRepeticiones(numeros, mayor);

        // Mostrar resultados
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("El mayor número es: " + mayor);
        System.out.println("Se repite " + repeticiones + " vez/veces");

        scanner.close();
    }

    public static int encontrarMaximo(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    public static int contarRepeticiones(int[] arr, int valor) {
    int contador=0;
    for (int num:arr){
        if (num==valor){
            contador++;
        }
    }
    return contador;
    }
}
