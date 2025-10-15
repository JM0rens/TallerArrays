package Arreglos;

import java.util.Scanner;

public class Exercise10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Cantidad de estudiantes (1-50): ");
        int n = scanner.nextInt();

        if (n < 1 || n > 50) {
            System.out.println("Error: Debe ser entre 1 y 50 estudiantes");
            return;
        }

        // Variables para estadísticas
        int totalHombres = 0, totalMujeres = 0;
        int hombresTrabajadores = 0, mujeresTrabajadoras = 0;
        double sueldoHombres = 0, sueldoMujeres = 0;

        // Encuesta
        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Estudiante " + (i + 1) + " ---");

            System.out.print("Cédula: ");
            String cedula = scanner.next();

            int genero;
            do {
                System.out.print("Género (1=Hombre, 2=Mujer): ");
                genero = scanner.nextInt();
            } while (genero != 1 && genero != 2);

            int trabaja;
            do {
                System.out.print("¿Trabaja? (1=Sí, 2=No): ");
                trabaja = scanner.nextInt();
            } while (trabaja != 1 && trabaja != 2);

            double sueldo = 0;
            if (trabaja == 1) {
                System.out.print("Sueldo: ");
                sueldo = scanner.nextDouble();
            }

            // Procesar datos
            if (genero == 1) {
                totalHombres++;
                if (trabaja == 1) {
                    hombresTrabajadores++;
                    sueldoHombres += sueldo;
                }
            } else {
                totalMujeres++;
                if (trabaja == 1) {
                    mujeresTrabajadoras++;
                    sueldoMujeres += sueldo;
                }
            }
        }

        // Resultados
        System.out.println("\n=== ESTADÍSTICAS ===");
        System.out.printf("Hombres: %.1f%%\n", (totalHombres * 100.0) / n);
        System.out.printf("Mujeres: %.1f%%\n", (totalMujeres * 100.0) / n);

        if (totalHombres > 0) {
            System.out.printf("\nHombres trabajan: %.1f%%\n", (hombresTrabajadores * 100.0) / totalHombres);
            System.out.printf("Sueldo promedio hombres: $%.2f\n",
                    hombresTrabajadores > 0 ? sueldoHombres / hombresTrabajadores : 0);
        }
        if(totalMujeres > 0) {
            System.out.printf("\nMujeres trabajan: %.1f%%\n", (mujeresTrabajadoras * 100.0) / totalMujeres);
            System.out.printf("sueldo promedio mujeres: $%.2f\n", mujeresTrabajadoras > 0 ? sueldoMujeres / mujeresTrabajadoras: 0);
        }
        scanner.close();
    }
}
