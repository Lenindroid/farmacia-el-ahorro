package com.mycompany.elahorro;
public class Pastilla extends Medicamento {
    private String numeroDeTabletas;
    private String miligramos;

    public String getNumeroDeTabletas() {
        return numeroDeTabletas;
    }

    public void setNumeroDeTabletas(String numeroDeTabletas) {
        this.numeroDeTabletas = numeroDeTabletas;
    }

    public String getMiligramos() {
        return miligramos;
    }

    public void setMiligramos(String miligramos) {
        this.miligramos = miligramos;
    }
    
}
