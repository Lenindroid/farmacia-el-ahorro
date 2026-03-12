package com.mycompany.elahorro;
import java.util.ArrayList;
import java.time.LocalDate;
import javax.swing.JOptionPane;

public class Inventario {
    private final ArrayList<Medicamento> medicamentos = new ArrayList();    
    
    public ArrayList<Medicamento> getMedicamentos() {
        return medicamentos;
    }
    
    public void agregarMedicamento(Medicamento medicamento) {
        this.medicamentos.add(medicamento);
        JOptionPane.showMessageDialog(null, "Medicamento guardado en posición " + this.medicamentos.size() + ".", "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void eliminarMedicamento(int indice) {
        if (indice >= 0 && indice < this.medicamentos.size()) {
            this.medicamentos.remove(indice);
            JOptionPane.showMessageDialog(null, "Medicamento eliminado con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Índice inválido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void listarMedicamentos() {
        if (this.medicamentos.isEmpty()) {
            JOptionPane.showMessageDialog(null, "--- LISTA DE MEDICAMENTOS ---\n\n(Vacío)", "Lista de Medicamentos", JOptionPane.PLAIN_MESSAGE);
        }
        for (int i = 0; i < this.medicamentos.size(); i++) {
            JOptionPane.showMessageDialog(null, "--- LISTA DE MEDICAMENTOS ---\n\n" + (i + 1) + ". " + this.medicamentos.get(i).toString(), "Medicamento " + (i + 1) + " de " + this.medicamentos.size(), JOptionPane.PLAIN_MESSAGE);
        }
    }
    
    public void listarMedicamentos(boolean buscarGenerico, int tipo) {
        String titulo = buscarGenerico ? "GENÉRICOS ---" : "PATENTE ---";
        int encontrados = 0;
        
        for (int i = 0; i < this.medicamentos.size(); i++) {
            if (tipo == 1 && !(this.medicamentos.get(i) instanceof Pastilla)) continue;
            if (tipo == 2 && !(this.medicamentos.get(i) instanceof Jarabe)) continue;
            if (tipo == 3 && !(this.medicamentos.get(i) instanceof Pomada)) continue;
            if (this.medicamentos.get(i).isGenerico() == buscarGenerico) {
                JOptionPane.showMessageDialog(null, "--- LISTA DE MEDICAMENTOS " + titulo + "\n\n" + (i + 1) + ". " + this.medicamentos.get(i).toString(), "Resultado Encontrado", JOptionPane.PLAIN_MESSAGE);
                encontrados++;
            }
        }
        if (encontrados == 0) JOptionPane.showMessageDialog(null, "(No hay medicamentos en esta categoría)", "Búsqueda Vacía", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void listarMedicamentos(String tipo) {
        String titulo = "";
        if (tipo.equalsIgnoreCase("a")) titulo = "PASTILLAS";
        if (tipo.equalsIgnoreCase("b")) titulo = "JARABES";
        if (tipo.equalsIgnoreCase("c")) titulo = "POMADAS";
        int encontrados = 0;
        
        for (int i = 0; i < this.medicamentos.size(); i++) {
            if (tipo.equalsIgnoreCase("a") && !(this.medicamentos.get(i) instanceof Pastilla)) continue;
            if (tipo.equalsIgnoreCase("b")  && !(this.medicamentos.get(i) instanceof Jarabe)) continue;
            if (tipo.equalsIgnoreCase("c") && !(this.medicamentos.get(i) instanceof Pomada)) continue;
            JOptionPane.showMessageDialog(null, "--- LISTA DE " + titulo + " ---\n\n" + (i + 1) + ". " + this.medicamentos.get(i).toString(), "Resultado Encontrado", JOptionPane.PLAIN_MESSAGE);
            encontrados++;
        }
        if (encontrados == 0) JOptionPane.showMessageDialog(null, "(No hay medicamentos en esta categoría)", "Búsqueda Vacía", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void modificarPreciosPorcentaje(int opcionMenu, double porcentaje) {
        for (Medicamento medicamento : this.medicamentos) {
            if (medicamento instanceof Pastilla && opcionMenu == 1) {
                medicamento.aplicarAumento(porcentaje);
            } else if (medicamento instanceof Jarabe && opcionMenu == 2) {
                medicamento.aplicarAumento(porcentaje);
            } else if (medicamento instanceof Pomada && opcionMenu == 3) {
                medicamento.aplicarAumento(porcentaje);
            }
        }
    }
    
    public void modificarPrecioMedicamento(int indice, double nuevoPrecio) {
        if (indice >= 0 && indice < this.medicamentos.size()) {
            this.medicamentos.get(indice).modificarPrecioPublico(nuevoPrecio);
            JOptionPane.showMessageDialog(null, "Operación realizada con éxito.", "Éxito", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Índice inválido.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void imprimirResumen(boolean buscarGenerico) {
        int cantPastillas = 0, cantJarabes = 0, cantPomadas = 0;
        float sumaPreciosPastillas = 0, sumaPreciosJarabes = 0, sumaPreciosPomadas = 0;
        float sumaCostosTotal = 0;

        for (int i = 0; i < this.medicamentos.size(); i++) {
            if (this.medicamentos.get(i).isGenerico() == buscarGenerico) {
                if (this.medicamentos.get(i) instanceof Pastilla) {
                    cantPastillas++;
                    sumaPreciosPastillas += this.medicamentos.get(i).getPrecioPublico();
                } else if (this.medicamentos.get(i) instanceof Jarabe) {
                    cantJarabes++;
                    sumaPreciosJarabes += this.medicamentos.get(i).getPrecioPublico();
                } else if (this.medicamentos.get(i) instanceof Pomada) {
                    cantPomadas++;
                    sumaPreciosPomadas += this.medicamentos.get(i).getPrecioPublico();
                }
                sumaCostosTotal += this.medicamentos.get(i).getCosto();
            }
        }

        int totalMedicamentos = cantPastillas + cantJarabes + cantPomadas;
        float sumaPreciosTotal = sumaPreciosPastillas + sumaPreciosJarabes + sumaPreciosPomadas;
        String tipo = buscarGenerico ? "GENÉRICOS" : "DE PATENTE";
        
        String resumenFinal = "--- RESUMEN DE MEDICAMENTOS " + tipo + " ---\n\n" +
                              "Pastillas: " + cantPastillas + " | Suma de precios: $" + sumaPreciosPastillas + "\n" +
                              "Jarabes:   " + cantJarabes + "   | Suma de precios: $" + sumaPreciosJarabes + "\n" +
                              "Pomadas:   " + cantPomadas + "   | Suma de precios: $" + sumaPreciosPomadas + "\n" +
                              "---------------------------------------------\n" +
                              "TOTAL DE MEDICAMENTOS: " + totalMedicamentos + "\n" +
                              "SUMA TOTAL DE COSTOS:  $" + sumaCostosTotal + "\n" +
                              "SUMA TOTAL DE PRECIOS: $" + sumaPreciosTotal;
                              
        JOptionPane.showMessageDialog(null, resumenFinal, "Resumen de Inventario", JOptionPane.PLAIN_MESSAGE);
    }
    
    public void buscarPorNombre(String nombre) {
        int encontrados = 0;
        for (int i = 0; i < this.medicamentos.size(); i++) {
            if (this.medicamentos.get(i).getNombre().equalsIgnoreCase(nombre)) {
               this.medicamentos.get(i).formatoAmplio(); 
               encontrados++;
            }
        }
        if (encontrados == 0) JOptionPane.showMessageDialog(null, "No se encontraron resultados.", "Búsqueda", JOptionPane.INFORMATION_MESSAGE);
    }

    public void buscarPorCodigo(String codigo) {
        int encontrados = 0;
        for (int i = 0; i < this.medicamentos.size(); i++) {
            if (this.medicamentos.get(i).getCodigoDeBarras().equalsIgnoreCase(codigo)) {
               this.medicamentos.get(i).formatoAmplio();
               encontrados++;
            }
        }
        if (encontrados == 0) JOptionPane.showMessageDialog(null, "No se encontraron resultados.", "Búsqueda", JOptionPane.INFORMATION_MESSAGE);
    }

    public void buscarPorAno(String ano) {
        int encontrados = 0;
        for (int i = 0; i < this.medicamentos.size(); i++) {
            if (this.medicamentos.get(i).getFechaFabricacion().contains(ano)) {
                JOptionPane.showMessageDialog(null, "Medicamento del año " + ano + ":\n\n" + this.medicamentos.get(i).toString(), "Resultado Encontrado", JOptionPane.INFORMATION_MESSAGE);
                encontrados++;
            }
        }
        if (encontrados == 0) JOptionPane.showMessageDialog(null, "No se encontraron resultados para el año " + ano + ".", "Búsqueda", JOptionPane.INFORMATION_MESSAGE);
    }

    public void buscarCaducados() {
        LocalDate hoy = LocalDate.now();
        String fechaActual = hoy.toString();
        int encontrados = 0;
        for (int i = 0; i < this.medicamentos.size(); i++) {
            if (this.medicamentos.get(i).getFechaCaducidad().compareTo(fechaActual) < 0) {
                JOptionPane.showMessageDialog(null, "¡Medicamento caducado!\n\n" + this.medicamentos.get(i).toString(), "Alerta de Caducidad", JOptionPane.WARNING_MESSAGE);
                encontrados++;
            }
        }
        
        if (encontrados == 0) JOptionPane.showMessageDialog(null, "No se encontraron medicamentos caducados.", "Inventario Sano", JOptionPane.INFORMATION_MESSAGE);
    }
    
    public void ordenarBurbuja(int criterio) {
        for (int i = 0; i < this.medicamentos.size() - 1; i++) {
            for (int j = 0; j < this.medicamentos.size() - i - 1; j++) {
                boolean intercambiar = false;
                if (criterio == 1) {
                    if (this.medicamentos.get(j).getNombre().compareToIgnoreCase(this.medicamentos.get(j + 1).getNombre()) > 0) intercambiar = true;
                } else if (criterio == 2) {
                    if (this.medicamentos.get(j).getPrecioPublico() > this.medicamentos.get(j + 1).getPrecioPublico()) intercambiar = true;
                }
                if (intercambiar) {
                    Medicamento temp = this.medicamentos.get(j);
                    this.medicamentos.set(j, this.medicamentos.get(j + 1));
                    this.medicamentos.set(j + 1, temp);
                }
            }
        }
        this.listarMedicamentos();
    }
}