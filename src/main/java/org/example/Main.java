package org.example;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        int[] edades = new int[10];
        int edad;

        // 1. Entrada de datos
        for (int i = 0; i < 10; i++) {
            edad = Integer.parseInt(JOptionPane.showInputDialog
                    (null, "Ingrese la edad #" + (i + 1) + ": "));
            edades[i] = edad;
        }

        // 2. Mostrar todas las edades ingresadas
        StringBuilder mensajeTodo = new StringBuilder();
        mensajeTodo.append("Lista completa de edades:\n");
        for (int e : edades) {
            mensajeTodo.append(e).append("\n");
        }
        JOptionPane.showMessageDialog(null, mensajeTodo.toString(),
                "Edades Ingresadas", JOptionPane.INFORMATION_MESSAGE);

        // 3. Mostrar solo las edades mayores a 18 y menores a 25
        StringBuilder mensajeFiltro = new StringBuilder();
        mensajeFiltro.append("Edades mayores a 18 y menores a 25:\n");

        for (int e : edades) {
            if (e > 18 && e < 25) {
                mensajeFiltro.append(e).append("\n");
            }
        }

        JOptionPane.showMessageDialog(null, mensajeFiltro.toString(),
                "Edades (18-25)", JOptionPane.INFORMATION_MESSAGE);

    }
}