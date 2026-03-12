package com.mycompany.elahorro;
import javax.swing.JOptionPane; 

public class Pastilla extends Medicamento {
    private String numeroDeTabletas;
    private String miligramos;

    public Pastilla(String numeroDeTabletas, String miligramos, String nombre, String laboratorio, boolean generico, String codigoDeBarras, double costo, double precioPublico, String fechaFabricacion, String fechaCaducidad) {
        super(nombre, laboratorio, generico, codigoDeBarras, costo, precioPublico, fechaFabricacion, fechaCaducidad);
        this.numeroDeTabletas = numeroDeTabletas;
        this.miligramos = miligramos;
    }
    
    public String getNumeroDeTabletas() {
        return numeroDeTabletas;
    }

    public String getMiligramos() {
        return miligramos;
    }
    
    @Override
    public void formatoAmplio() {
        String infoBase = super.obtenerDatosBase(); 
        String infoPastilla = infoBase + "\nTabletas: " + this.numeroDeTabletas + " | Miligramos: " + this.miligramos +
                              "\n---------------------------------------------------";
        JOptionPane.showMessageDialog(null, infoPastilla, "Detalles del Medicamento (Pastilla)", JOptionPane.PLAIN_MESSAGE);
    }
}