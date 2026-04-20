package org.example.ejercicios;

import javax.swing.*;

public class Ejercicio1 {
    public static void main(String[] args) {

        // 1. Preguntamos al usuario cuántos números desea ingresar
        int tamaño = Integer.parseInt(JOptionPane.showInputDialog("¿Cuántos números vas a sumar?"));

        // 2. Creamos el arreglo con ese tamaño
        double[] numeros = new double[tamaño];
        double sumaTotal = 0;

        // 3. Ciclo para capturar los datos
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el número #" + (i + 1) + ":"));

            // 4. Vamos sumando de una vez (esto es más eficiente)
            sumaTotal += numeros[i];
        }

        // 5. Construimos el mensaje final
        StringBuilder reporte = new StringBuilder("Valores ingresados:\n");
        for (double n : numeros) {
            reporte.append("[").append(n).append("] ");
        }

        reporte.append("\n\nLa suma total es: ").append(sumaTotal);

        // 6. Mostramos el resultado
        JOptionPane.showMessageDialog(null, reporte.toString(), "Resultado Final", JOptionPane.INFORMATION_MESSAGE);
    }
}
