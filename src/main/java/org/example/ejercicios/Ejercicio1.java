package org.example.ejercicios;

import javax.swing.*;

public class Ejercicio1 {
    public static void main(String[] args) {

        int tamaño = Integer.parseInt(JOptionPane.showInputDialog("¿Cuántos números vas a sumar?"));

        double[] numeros = new double[tamaño];
        double sumaTotal = 0;

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el número #" + (i + 1) + ":"));

            sumaTotal += numeros[i];
        }

        StringBuilder reporte = new StringBuilder("Valores ingresados:\n");
        for (double n : numeros) {
            reporte.append("[").append(n).append("] ");
        }

        reporte.append("\n\nLa suma total es: ").append(sumaTotal);

        JOptionPane.showMessageDialog(null, reporte.toString(), "Resultado Final", JOptionPane.INFORMATION_MESSAGE);
    }
}
