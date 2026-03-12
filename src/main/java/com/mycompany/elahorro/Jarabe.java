package com.mycompany.elahorro;
import javax.swing.JOptionPane; 

public class Jarabe extends Medicamento {
    
    private String mililitrosFrasco;
    private boolean tieneFrascoDosificador;

    public Jarabe(String mililitrosFrasco, boolean tieneFrascoDosificador, String nombre, String laboratorio, boolean generico, String codigoDeBarras, double costo, double precioPublico, String fechaFabricacion, String fechaCaducidad) {
        super(nombre, laboratorio, generico, codigoDeBarras, costo, precioPublico, fechaFabricacion, fechaCaducidad);
        this.mililitrosFrasco = mililitrosFrasco;
        this.tieneFrascoDosificador = tieneFrascoDosificador;
    }
    
    public String getMililitrosFrasco() {
        return mililitrosFrasco;
    }

    public boolean getTieneFrascoDosificador() {
        return tieneFrascoDosificador;
    }

    public void setTieneFrascoDosificador(boolean tieneFrascoDosificador) {
        this.tieneFrascoDosificador = tieneFrascoDosificador;
    }
    
    @Override
    public void formatoAmplio() {
        String infoBase = super.obtenerDatosBase(); 
        
        String infoJarabe = infoBase + "\nMililitros: " + this.mililitrosFrasco + " | Vaso dosificador: " + (this.tieneFrascoDosificador ? "Sí" : "No") +
                            "\n---------------------------------------------------";
        JOptionPane.showMessageDialog(null, infoJarabe, "Detalles del Medicamento (Jarabe)", JOptionPane.PLAIN_MESSAGE);
    }
    
}