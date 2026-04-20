package org.example.ejercicios;

import javax.swing.*;

public class Ejercicio2 {
    public static void main(String[] args) {

        // 1. Preguntamos cuántos números queremos comparar
        int tamaño = Integer.parseInt(JOptionPane.showInputDialog("¿De cuántos números será el arreglo?"));
        int[] numeros = new int[tamaño];

        // 2. Pedimos los números al usuario
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el número #" + (i + 1) + ":"));
        }

        // 3. Lógica para encontrar el MAYOR
        // Suponemos que el primero es el más grande para empezar a comparar
        int mayor = numeros[0];

        for (int i = 1; i < numeros.length; i++) {
            // Si el número actual es más grande que nuestro "campeón" actual...
            if (numeros[i] > mayor) {
                // ...entonces el número actual es el nuevo mayor
                mayor = numeros[i];
            }
        }

        // 4. Mostramos el resultado
        JOptionPane.showMessageDialog(null,
                "El valor más grande encontrado es: " + mayor,
                "Número Mayor", JOptionPane.INFORMATION_MESSAGE);
    }

}
