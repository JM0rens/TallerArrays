package Arreglos;

import herramientas.Coherramientas;
import javax.swing.*;
import java.util.Scanner;

public class Exercise8 {

        public static void execute() {
            int size = Coherramientas.readInteger("Ingrese la cantidad de números");
            int[] numeros = Coherramientas.readIntegerArray("Ingrese número ",size);
            ///  la parte del factorial
            long[] factorials = new long[size];
            for(int i=0; i<size; i++) {
                factorials[i] = Coherramientas.calculateFactorial(numeros[i]);
            }
            JOptionPane.showMessageDialog(null,
                    Coherramientas.showArrayLongs(factorials));


        }
    }
