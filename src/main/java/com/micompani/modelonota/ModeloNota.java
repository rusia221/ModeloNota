package com.micompani.modelonota;

/**
 *
 * @author yese2
 */
public class ModeloNota {
    // Atributo privado según el diagrama
    private double valor;

    // Métodos Get y Set
    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    // Lógica para determinar la categoría
    public String obtenerCategoria() {
        if (valor < 0 || valor > 10) {
            return "Nota inválida";
        } else if (valor < 5) {
            return "Insuficiente";
        } else if (valor < 6) {
            return "Suficiente";
        } else if (valor < 9) {
            return "Bien";
        } else {
            return "Excelente";
        }
    }
}