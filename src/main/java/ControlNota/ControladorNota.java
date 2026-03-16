/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ControlNota;

import Vistanota.Vista;
import com.micompani.modelonota.ModeloNota;

public class ControladorNota {
    private ModeloNota modelo;
    private Vista vista;

    public ControladorNota(ModeloNota modelo, Vista vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {
        double notaIngresada = vista.pedirNota();

        modelo.setValor(notaIngresada);
        String categoria = modelo.obtenerCategoria();
        vista.mostrarResultado(categoria);
    }

    public static void main(String[] args) {
        ModeloNota modelo = new ModeloNota();
        Vista vista = new Vista();
        ControladorNota controlador = new ControladorNota(modelo, vista);

        controlador.iniciar();
    }
}
