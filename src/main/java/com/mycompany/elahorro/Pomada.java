package com.mycompany.elahorro;
import javax.swing.JOptionPane; 

public class Pomada extends Medicamento {
    private String gramosTubo;

    public Pomada(String gramosTubo, String nombre, String laboratorio, boolean generico, String codigoDeBarras, double costo, double precioPublico, String fechaFabricacion, String fechaCaducidad) {
        super(nombre, laboratorio, generico, codigoDeBarras, costo, precioPublico, fechaFabricacion, fechaCaducidad);
        this.gramosTubo = gramosTubo;
    }
    
    public String getGramosTubo() {
        return gramosTubo;
    }
    
    @Override
    public void formatoAmplio() {
        String infoBase = super.obtenerDatosBase(); 
        String infoPomada = infoBase + "\nGramos en el tubo: " + this.gramosTubo + " gr\n" +
                            "---------------------------------------------------";
        
        JOptionPane.showMessageDialog(null, infoPomada, "Detalles del Medicamento (Pomada)", JOptionPane.PLAIN_MESSAGE);
    }
    
}