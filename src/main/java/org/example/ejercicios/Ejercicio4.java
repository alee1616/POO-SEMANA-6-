package org.example.ejercicios;

import javax.swing.*;

public class Ejercicio4 {
    public static void main(String[] args) {

        int n = Integer.parseInt(JOptionPane.showInputDialog("¿Cuántos elementos tendrá el arreglo?"));
        int[] numeros = new int[n];

        for (int i = 0; i < n; i++) {
            numeros[i] = Integer.parseInt(JOptionPane.showInputDialog("Ingrese valor #" + (i + 1) + ":"));
        }

        String original = "";
        for (int num : numeros) original += num + " ";

        for (int i = 0; i < n / 2; i++) {
            int temporal = numeros[i];

            numeros[i] = numeros[n - 1 - i];
            numeros[n - 1 - i] = temporal;
        }

        String invertido = "";
        for (int num : numeros) invertido += num + " ";

        JOptionPane.showMessageDialog(null,
                "Arreglo Original: [ " + original + "]\n" +
                        "Arreglo Invertido: [ " + invertido + "]",
                "Inversión de Arreglo", JOptionPane.INFORMATION_MESSAGE);
    }
}
