/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vistanota;

/**
 *
 * @author yese2
 */
import java.util.Scanner;

public class Vista {
    private Scanner scanner;

    public Vista() {
        this.scanner = new Scanner(System.in);
    }

    // Método para pedir la nota
    public double pedirNota() {
        double nota = -1;
        boolean valido = false;
        while (!valido) {
            System.out.print("Ingrese una nota de 0 a 10: ");
            String entrada = scanner.nextLine();
            try {
                // Reemplazamos coma por punto para aceptar ambos formatos
                entrada = entrada.replace(",", ".");
                nota = Double.parseDouble(entrada);
                if (nota >= 0 && nota <= 10) {
                    valido = true;
                } else {
                    System.out.println("Error: La nota debe estar entre 0 y 10.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un número válido (ejemplo: 7.5).");
            }
        }
        return nota;
    }

    public void mostrarResultado(String categoria) {
        System.out.println("---------------------------");
        System.out.println("Resultado: " + categoria);
        System.out.println("---------------------------");
    }
}
