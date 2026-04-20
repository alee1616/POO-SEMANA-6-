package org.example.ejercicios;

import javax.swing.*;

public class Ejercicio2 {
    public static void main(String[] args) {

        int tamaño = Integer.parseInt(JOptionPane.showInputDialog("¿De cuántos números será el arreglo?"));
        int[] numeros = new int[tamaño];

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número #" + (i + 1) + ":"));
        }

        int mayor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
        }

        JOptionPane.showMessageDialog(null,
                "El valor más grande encontrado es: " + mayor,
                "Número Mayor", JOptionPane.INFORMATION_MESSAGE);
    }

}
