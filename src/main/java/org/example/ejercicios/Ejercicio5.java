package org.example.ejercicios;

import javax.swing.*;

public class Ejercicio5 {
    public static void main(String[] args) {

        int n = Integer.parseInt(JOptionPane.showInputDialog("¿Cuántos elementos tendrá el arreglo?"));
        int[] original = new int[n];

        for (int i = 0; i < n; i++) {
            original[i] = Integer.parseInt(JOptionPane.showInputDialog("Ingrese valor #" + (i + 1) + ":"));
        }

        int[] unicos = new int[n];
        int cantidadUnicos = 0;

        for (int i = 0; i < n; i++) {
            boolean yaExiste = false;

            for (int j = 0; j < cantidadUnicos; j++) {
                if (original[i] == unicos[j]) {
                    yaExiste = true;
                    break;
                }
            }

            if (!yaExiste) {
                unicos[cantidadUnicos] = original[i];
                cantidadUnicos++;
            }
        }

        StringBuilder resultado = new StringBuilder("Arreglo sin duplicados:\n[ ");
        for (int i = 0; i < cantidadUnicos; i++) {
            resultado.append(unicos[i]).append(" ");
        }
        resultado.append("]");

        JOptionPane.showMessageDialog(null, resultado.toString(),
                "Elementos Únicos", JOptionPane.INFORMATION_MESSAGE);
    }
}
