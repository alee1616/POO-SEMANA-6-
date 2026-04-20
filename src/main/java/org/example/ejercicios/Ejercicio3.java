package org.example.ejercicios;

import javax.swing.*;

public class Ejercicio3 {
    public static void main(String[] args) {

        int tamaño = Integer.parseInt(JOptionPane.showInputDialog("¿Cuántos números ingresarás?"));
        int[] numeros = new int[tamaño];

        int contadorPares = 0;

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número #" + (i + 1) + ":"));

            if (numeros[i] % 2 == 0) {
                contadorPares++; // Incrementamos el contador
            }
        }

        String mensaje = "De los " + tamaño + " números ingresados,\n" +
                "hay un total de: " + contadorPares + " números pares.";

        JOptionPane.showMessageDialog(null, mensaje, "Conteo de Pares", JOptionPane.INFORMATION_MESSAGE);
    }
}
