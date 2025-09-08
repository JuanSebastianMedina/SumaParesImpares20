/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sumaparesimpares20;

/**
 * @author juanse
 * Fecha de creación: domingo 07 de septiembre de 2025
 * Requerimientos: Pide números enteros hasta que el usuario ingrese 0. 
 * Con while, calcula y muestra la suma de números pares y la suma de impares.
 */
import javax.swing.JOptionPane;
public class SumaParesImpares20 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO
        int totalPar = 0;
        int totalImpar = 0;
        int numero = -1;
        while (numero != 0) {
            numero = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un número"));
            if (numero != 0) {
                if (numero%2 == 0){
                    totalPar += numero;
                } else {
                    totalImpar += numero;
                }
            }
        }
        JOptionPane.showMessageDialog(null, "Suma de pares: " + totalPar + " \n suma impares: " + totalImpar);
    }
}
