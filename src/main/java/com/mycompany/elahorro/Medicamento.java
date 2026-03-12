package com.mycompany.elahorro;

import javax.swing.JOptionPane;

public class Medicamento {
    private String nombre;
    private String laboratorio;
    private boolean generico;
    private String codigoDeBarras;
    private double costo;
    private double precioPublico;
    private String fechaFabricacion;
    private String fechaCaducidad;

    public Medicamento(String nombre, String laboratorio, boolean generico, String codigoDeBarras, double costo, double precioPublico, String fechaFabricacion, String fechaCaducidad) {
        this.nombre = nombre;
        this.laboratorio = laboratorio;
        this.generico = generico;
        this.codigoDeBarras = codigoDeBarras;
        this.costo = costo;
        this.precioPublico = precioPublico;
        this.fechaFabricacion = fechaFabricacion;
        this.fechaCaducidad = fechaCaducidad;
    }
    

    public String getNombre() {
        return nombre;
    }

    public String getLaboratorio() {
        return laboratorio;
    }

    public boolean isGenerico() {
        return generico;
    }

    public String getCodigoDeBarras() {
        return codigoDeBarras;
    }

    public double getCosto() {
        return costo;
    }

    public double getPrecioPublico() {
        return precioPublico;
    }


    public String getFechaFabricacion() {
        return fechaFabricacion;
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void modificarPrecioPublico(double nuevoPrecio) {
        this.precioPublico = nuevoPrecio;
    }
    
    public void aplicarAumento(double porcentaje) {
        this.costo = this.costo * (1 + (porcentaje / 100));
    }
    
    public String obtenerDatosBase() {
        return "Nombre: " + this.getNombre() + 
               "\nLaboratorio: " + this.getLaboratorio() + 
               "\nCódigo de Barras: " + this.getCodigoDeBarras() +
               "\nCosto: $" + this.getCosto() + 
               "\nPrecio al Público: $" + this.getPrecioPublico() +
               "\nFecha de Fabricación: " + this.getFechaFabricacion() + 
               "\nFecha de Caducidad: " + this.getFechaCaducidad() + 
               "\nEs Genérico: " + (this.isGenerico() ? "Sí" : "No");
    }

    public void formatoAmplio() {
        JOptionPane.showMessageDialog(null, obtenerDatosBase(), "Detalles del Medicamento", JOptionPane.PLAIN_MESSAGE);
    }
    
    @Override
    public String toString() {
        String tipo = generico ? "Generico" : "Patente";
        return nombre + ", " + laboratorio + ", " + tipo + ", $" + precioPublico;
    }
}
