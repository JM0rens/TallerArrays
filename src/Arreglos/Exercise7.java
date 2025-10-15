package Arreglos;
import java.util.Scanner;
public class Exercise7 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];

        System.out.println("Ingrese 10 números:");
        for (int i = 0; i < 10; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numeros[i] = scanner.nextInt();
        }

        int posicion = 0;
        int mayorSuma = 0;

        System.out.println("\nAnálisis de dígitos:");
        for (int i = 0; i < numeros.length; i++) {
            int suma = calcularSumaDigitos(numeros[i]);
            System.out.println("Número " + numeros[i] + " → Suma: " + suma);

            if (suma > mayorSuma) {
                mayorSuma = suma;
                posicion = i;
            }
        }
        System.out.println("\n el numero con mayor suma de digitos es: " + numeros[posicion]);
        System.out.println("posicion en el arreglo: " + (posicion + 1));
    }
    public static int calcularSumaDigitos(int num){
    int suma = 0;
    int n= Math.abs(num);
    while (n > 0){
        suma += n%10;
        n /= 10;
    }
    return suma;
    }
}
