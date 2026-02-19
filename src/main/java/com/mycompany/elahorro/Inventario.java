package com.mycompany.elahorro;

public class Inventario {
    private int numeroPastillas = 0;
    private int numeroJarabes = 0;
    private int numeroPomadas = 0;
        
    private Pastilla pastillas[] = new Pastilla[150];
    private Pomada pomadas[] = new Pomada[100];
    private Jarabe jarabes[] = new Jarabe[100];

    public int getNumeroPastillas() {
        return numeroPastillas;
    }

    public void setNumeroPastillas(int numeroPastillas) {
        this.numeroPastillas = numeroPastillas;
    }

    public int getNumeroJarabes() {
        return numeroJarabes;
    }

    public void setNumeroJarabes(int numeroJarabes) {
        this.numeroJarabes = numeroJarabes;
    }

    public int getNumeroPomadas() {
        return numeroPomadas;
    }

    public void setNumeroPomadas(int numeroPomadas) {
        this.numeroPomadas = numeroPomadas;
    }

    public Pastilla[] getPastillas() {
        return pastillas;
    }

    public void setPastillas(Pastilla[] pastillas) {
        this.pastillas = pastillas;
    }

    public Pomada[] getPomadas() {
        return pomadas;
    }

    public void setPomadas(Pomada[] pomadas) {
        this.pomadas = pomadas;
    }

    public Jarabe[] getJarabes() {
        return jarabes;
    }

    public void setJarabes(Jarabe[] jarabes) {
        this.jarabes = jarabes;
    }
    
    public void agregarPastilla(Pastilla p) {
        if (numeroPastillas < pastillas.length) {
            pastillas[numeroPastillas] = p;
            numeroPastillas++;
            System.out.println("Pastilla guardada en posicion " + numeroPastillas);
        } else {
            System.out.println("Error: Inventario de pastillas lleno.");
        }
    }
    
    public void agregarJarabe(Jarabe j) {
        if (numeroJarabes < jarabes.length) {
            jarabes[numeroJarabes] = j;
            numeroJarabes++;
            System.out.println("Jarabe guardado en posicion " + numeroJarabes);
        } else {
            System.out.println("Error: Inventario de jarabes lleno.");
        }
    }
    
    public void agregarPomada(Pomada p) {
        if (numeroPomadas < pomadas.length) {
            pomadas[numeroPomadas] = p;
            numeroPomadas++;
            System.out.println("Pomada guardada en posicion " + numeroPomadas);
        } else {
            System.out.println("Error: Inventario de pomadas lleno.");
        }
    }
    
    public void eliminarPastilla(int indice) {
        if (indice >= 0 && indice < numeroPastillas) {
            for (int i = indice; i < numeroPastillas - 1; i++) {
                pastillas[i] = pastillas[i + 1];
            }
            pastillas[numeroPastillas - 1] = null; 
            numeroPastillas--;
            System.out.println("Pastilla eliminada con exito.");
        } else {
            System.out.println("Indice invalido.");
        }
    }
    
    public void eliminarJarabe(int indice) {
        if (indice >= 0 && indice < numeroJarabes) {
            for (int i = indice; i < numeroJarabes - 1; i++) {
                jarabes[i] = jarabes[i + 1];
            }
            jarabes[numeroJarabes - 1] = null; 
            numeroJarabes--; 
            System.out.println("Jarabe eliminado con exito.");
        } else {
            System.out.println("Indice invalido.");
        }
    }

    public void eliminarPomada(int indice) {
        if (indice >= 0 && indice < numeroPomadas) {
            for (int i = indice; i < numeroPomadas - 1; i++) {
                pomadas[i] = pomadas[i + 1];
            }
            pomadas[numeroPomadas - 1] = null; 
            numeroPomadas--; 
            System.out.println("Pomada eliminada con exito.");
        } else {
            System.out.println("Indice invalido.");
        }
    }
    
    public void listarPastillas() {
        System.out.println("--- LISTA DE PASTILLAS ---");
        if (numeroPastillas == 0) System.out.println("(Vacio)");
        for (int i = 0; i < numeroPastillas; i++) {
            System.out.println((i + 1) + ". " + pastillas[i].toString());
        }
    }
    
    public void listarPastillas(boolean buscarGenerico) {
        String titulo = buscarGenerico ? "GENERICOS ---" : "PATENTE ---";
        System.out.println("--- LISTA DE PASTILLAS " + titulo);

        int encontrados = 0;
        for (int i = 0; i < numeroPastillas; i++) {
            if (pastillas[i].isGenerico() == buscarGenerico) {
                System.out.println((i + 1) + ". " + pastillas[i].toString());
                encontrados++;
            }
        }
        if (encontrados == 0) System.out.println("(No hay medicamentos en esta categoria)");
    }

    public void listarJarabes() {
        System.out.println("--- LISTA DE JARABES ---");
        if (numeroJarabes == 0) System.out.println("(Vacio)");
        for (int i = 0; i < numeroJarabes; i++) {
            System.out.println((i + 1) + ". " + jarabes[i].toString());
        }
    }

    public void listarJarabes(boolean buscarGenerico) {
        String titulo = buscarGenerico ? "GENERICOS ---" : "PATENTE ---";
        System.out.println("--- LISTA DE JARABES " + titulo);

        int encontrados = 0;
        for (int i = 0; i < numeroJarabes; i++) {
            if (jarabes[i].isGenerico() == buscarGenerico) {
                System.out.println((i + 1) + ". " + jarabes[i].toString());
                encontrados++;
            }
        }
        if (encontrados == 0) System.out.println("(No hay medicamentos en esta categoria)");
    }
    
    public void listarPomadas() {
        System.out.println("--- LISTA DE POMADAS ---");
        if (numeroPomadas == 0) System.out.println("(Vacio)");
        for (int i = 0; i < numeroPomadas; i++) {
            System.out.println((i + 1) + ". " + pomadas[i].toString());
        }
    }
    
    public void listarPomadas(boolean buscarGenerico) {
        String titulo = buscarGenerico ? "GENERICOS ---" : "PATENTE ---";
        System.out.println("--- LISTA DE POMADAS " + titulo);

        int encontrados = 0;
        for (int i = 0; i < numeroPomadas; i++) {
            if (pomadas[i].isGenerico() == buscarGenerico) {
                System.out.println((i + 1) + ". " + pomadas[i].toString());
                encontrados++;
            }
        }
        if (encontrados == 0) System.out.println("(No hay medicamentos en esta categoria)");
    }
    
    public void modificarPreciosPorcentaje(int tipo, float porcentaje) {
        if (tipo == 1) { 
            for (int i = 0; i < numeroPastillas; i++) {
                float nuevoPrecio = pastillas[i].getPrecioPublico() * (1 + porcentaje / 100);
                pastillas[i].setPrecioPublico(nuevoPrecio);
            }
        } else if (tipo == 2) { 
            for (int i = 0; i < numeroJarabes; i++) {
                float nuevoPrecio = jarabes[i].getPrecioPublico() * (1 + porcentaje / 100);
                jarabes[i].setPrecioPublico(nuevoPrecio);
            }
        } else if (tipo == 3) { 
            for (int i = 0; i < numeroPomadas; i++) {
                float nuevoPrecio = pomadas[i].getPrecioPublico() * (1 + porcentaje / 100);
                pomadas[i].setPrecioPublico(nuevoPrecio);
            }
        }
        System.out.println("Precios actualizados con exito.");
    }
    
    public void modificarPrecioPastilla(int indice, float nuevoPrecio) {
        if (indice >= 0 && indice < numeroPastillas) {
            pastillas[indice].setPrecioPublico(nuevoPrecio);
            System.out.println("Operacion realizada con exito");
        } else System.out.println("Indice invalido");
    }

    public void modificarPrecioJarabe(int indice, float nuevoPrecio) {
        if (indice >= 0 && indice < numeroJarabes) {
            jarabes[indice].setPrecioPublico(nuevoPrecio);
            System.out.println("Operacion realizada con exito");
        } else System.out.println("Indice invalido");
    }

    public void modificarPrecioPomada(int indice, float nuevoPrecio) {
        if (indice >= 0 && indice < numeroPomadas) {
            pomadas[indice].setPrecioPublico(nuevoPrecio);
            System.out.println("Operacion realizada con exito");
        } else System.out.println("Indice invalido");
    }

    public void modificarPrecioPastillasPorcentaje(float porcentaje) {
        for (int i = 0; i < numeroPastillas; i++) {
            float costo = pastillas[i].getCosto();
            pastillas[i].setPrecioPublico(costo + (costo * (porcentaje / 100.0f)));
        }
        System.out.println("Operacion realizada con exito");
    }

    public void modificarPrecioJarabesPorcentaje(float porcentaje) {
        for (int i = 0; i < numeroJarabes; i++) {
            float costo = jarabes[i].getCosto();
            jarabes[i].setPrecioPublico(costo + (costo * (porcentaje / 100.0f)));
        }
        System.out.println("Operacion realizada con exito");
    }

    public void modificarPrecioPomadasPorcentaje(float porcentaje) {
        for (int i = 0; i < numeroPomadas; i++) {
            float costo = pomadas[i].getCosto();
            pomadas[i].setPrecioPublico(costo + (costo * (porcentaje / 100.0f)));
        }
        System.out.println("Operacion realizada con exito");
    }
    
    public void imprimirResumen(boolean buscarGenerico) {
        int cantPastillas = 0, cantJarabes = 0, cantPomadas = 0;
        float sumaPreciosPastillas = 0, sumaPreciosJarabes = 0, sumaPreciosPomadas = 0;
        float sumaCostosTotal = 0;

        for (int i = 0; i < numeroPastillas; i++) {
            if (pastillas[i].isGenerico() == buscarGenerico) {
                cantPastillas++;
                sumaPreciosPastillas += pastillas[i].getPrecioPublico();
                sumaCostosTotal += pastillas[i].getCosto();
            }
        }

        for (int i = 0; i < numeroJarabes; i++) {
            if (jarabes[i].isGenerico() == buscarGenerico) {
                cantJarabes++;
                sumaPreciosJarabes += jarabes[i].getPrecioPublico();
                sumaCostosTotal += jarabes[i].getCosto();
            }
        }

        for (int i = 0; i < numeroPomadas; i++) {
            if (pomadas[i].isGenerico() == buscarGenerico) {
                cantPomadas++;
                sumaPreciosPomadas += pomadas[i].getPrecioPublico();
                sumaCostosTotal += pomadas[i].getCosto();
            }
        }

        int totalMedicamentos = cantPastillas + cantJarabes + cantPomadas;
        float sumaPreciosTotal = sumaPreciosPastillas + sumaPreciosJarabes + sumaPreciosPomadas;
        String tipo = buscarGenerico ? "GENERICOS" : "PATENTE";

        System.out.println("--- RESUMEN DE MEDICAMENTOS DE " + tipo + " ---");
        System.out.println("Pastillas: " + cantPastillas + " | Suma de precios: $" + sumaPreciosPastillas);
        System.out.println("Jarabes:   " + cantJarabes + " | Suma de precios: $" + sumaPreciosJarabes);
        System.out.println("Pomadas:   " + cantPomadas + " | Suma de precios: $" + sumaPreciosPomadas);
        System.out.println("---------------------------------------------");
        System.out.println("TOTAL DE MEDICAMENTOS: " + totalMedicamentos);
        System.out.println("SUMA TOTAL DE COSTOS:  $" + sumaCostosTotal);
        System.out.println("SUMA TOTAL DE PRECIOS: $" + sumaPreciosTotal);
    }
    
    private void formatoAmplioPastilla(Pastilla p) {
        System.out.println("Nombre: " + p.getNombre() + " | Lab: " + p.getLaboratorio() + " | Codigo: " + p.getCodigoDeBarras());
        System.out.println("Costo: $" + p.getCosto() + " | Precio: $" + p.getPrecioPublico() + " | Generico: " + p.isGenerico());
        System.out.println("Fabricacion: " + p.getFechaFabricacion() + " | Caducidad: " + p.getFechaCaducidad());
        System.out.println("Tabletas: " + p.getNumeroDeTabletas() + " | Miligramos: " + p.getMiligramos());
        System.out.println("---------------------------------------------------");
    }

    private void formatoAmplioJarabe(Jarabe j) {
        System.out.println("Nombre: " + j.getNombre() + " | Lab: " + j.getLaboratorio() + " | Codigo: " + j.getCodigoDeBarras());
        System.out.println("Costo: $" + j.getCosto() + " | Precio: $" + j.getPrecioPublico() + " | Generico: " + j.isGenerico());
        System.out.println("Fabricacion: " + j.getFechaFabricacion() + " | Caducidad: " + j.getFechaCaducidad());
        System.out.println("Mililitros: " + j.getMililitrosFrasco() + " | Vaso dosificador: " + j.tieneFrascoDosificador);
        System.out.println("---------------------------------------------------");
    }

    private void formatoAmplioPomada(Pomada m) {
        System.out.println("Nombre: " + m.getNombre() + " | Lab: " + m.getLaboratorio() + " | Codigo: " + m.getCodigoDeBarras());
        System.out.println("Costo: $" + m.getCosto() + " | Precio: $" + m.getPrecioPublico() + " | Generico: " + m.isGenerico());
        System.out.println("Fabricacion: " + m.getFechaFabricacion() + " | Caducidad: " + m.getFechaCaducidad());
        System.out.println("Gramos: " + m.getGramosTubo());
        System.out.println("---------------------------------------------------");
    }

    public void buscarPorNombre(String nombre) {
        int encontrados = 0;
        for (int i = 0; i < numeroPastillas; i++) {
            if (pastillas[i].getNombre().equalsIgnoreCase(nombre)) {
                formatoAmplioPastilla(pastillas[i]);
                encontrados++;
            }
        }
        for (int i = 0; i < numeroJarabes; i++) {
            if (jarabes[i].getNombre().equalsIgnoreCase(nombre)) {
                formatoAmplioJarabe(jarabes[i]);
                encontrados++;
            }
        }
        for (int i = 0; i < numeroPomadas; i++) {
            if (pomadas[i].getNombre().equalsIgnoreCase(nombre)) {
                formatoAmplioPomada(pomadas[i]);
                encontrados++;
            }
        }
        if (encontrados == 0) System.out.println("No se encontraron resultados.");
    }

    public void buscarPorCodigo(String codigo) {
        int encontrados = 0;
        for (int i = 0; i < numeroPastillas; i++) {
            if (pastillas[i].getCodigoDeBarras().equals(codigo)) {
                formatoAmplioPastilla(pastillas[i]);
                encontrados++;
            }
        }
        for (int i = 0; i < numeroJarabes; i++) {
            if (jarabes[i].getCodigoDeBarras().equals(codigo)) {
                formatoAmplioJarabe(jarabes[i]);
                encontrados++;
            }
        }
        for (int i = 0; i < numeroPomadas; i++) {
            if (pomadas[i].getCodigoDeBarras().equals(codigo)) {
                formatoAmplioPomada(pomadas[i]);
                encontrados++;
            }
        }
        if (encontrados == 0) System.out.println("No se encontraron resultados.");
    }

    public void buscarPorAno(String ano) {
        int encontrados = 0;
        for (int i = 0; i < numeroPastillas; i++) {
            if (pastillas[i].getFechaFabricacion().contains(ano)) {
                System.out.println(pastillas[i].toString());
                encontrados++;
            }
        }
        for (int i = 0; i < numeroJarabes; i++) {
            if (jarabes[i].getFechaFabricacion().contains(ano)) {
                System.out.println(jarabes[i].toString());
                encontrados++;
            }
        }
        for (int i = 0; i < numeroPomadas; i++) {
            if (pomadas[i].getFechaFabricacion().contains(ano)) {
                System.out.println(pomadas[i].toString());
                encontrados++;
            }
        }
        if (encontrados == 0) System.out.println("No se encontraron resultados.");
    }

    public void buscarCaducados(String fechaActual) {
        int encontrados = 0;
        for (int i = 0; i < numeroPastillas; i++) {
            if (pastillas[i].getFechaCaducidad().compareTo(fechaActual) < 0) {
                System.out.println(pastillas[i].toString());
                encontrados++;
            }
        }
        for (int i = 0; i < numeroJarabes; i++) {
            if (jarabes[i].getFechaCaducidad().compareTo(fechaActual) < 0) {
                System.out.println(jarabes[i].toString());
                encontrados++;
            }
        }
        for (int i = 0; i < numeroPomadas; i++) {
            if (pomadas[i].getFechaCaducidad().compareTo(fechaActual) < 0) {
                System.out.println(pomadas[i].toString());
                encontrados++;
            }
        }
        if (encontrados == 0) System.out.println("No se encontraron medicamentos caducados.");
    }
    
    public void ordenarPastillasBurbuja(int criterio) {
        for (int i = 0; i < numeroPastillas - 1; i++) {
            for (int j = 0; j < numeroPastillas - i - 1; j++) {
                boolean intercambiar = false;
                if (criterio == 1) {
                    if (pastillas[j].getNombre().compareToIgnoreCase(pastillas[j + 1].getNombre()) > 0) intercambiar = true;
                } else if (criterio == 2) {
                    if (pastillas[j].getPrecioPublico() > pastillas[j + 1].getPrecioPublico()) intercambiar = true;
                }
                if (intercambiar) {
                    Pastilla temp = pastillas[j];
                    pastillas[j] = pastillas[j + 1];
                    pastillas[j + 1] = temp;
                }
            }
        }
        listarPastillas();
    }

    public void ordenarJarabesBurbuja(int criterio) {
        for (int i = 0; i < numeroJarabes - 1; i++) {
            for (int j = 0; j < numeroJarabes - i - 1; j++) {
                boolean intercambiar = false;
                if (criterio == 1) {
                    if (jarabes[j].getNombre().compareToIgnoreCase(jarabes[j + 1].getNombre()) > 0) intercambiar = true;
                } else if (criterio == 2) {
                    if (jarabes[j].getPrecioPublico() > jarabes[j + 1].getPrecioPublico()) intercambiar = true;
                }
                if (intercambiar) {
                    Jarabe temp = jarabes[j];
                    jarabes[j] = jarabes[j + 1];
                    jarabes[j + 1] = temp;
                }
            }
        }
        listarJarabes();
    }

    public void ordenarPomadasBurbuja(int criterio) {
        for (int i = 0; i < numeroPomadas - 1; i++) {
            for (int j = 0; j < numeroPomadas - i - 1; j++) {
                boolean intercambiar = false;
                if (criterio == 1) {
                    if (pomadas[j].getNombre().compareToIgnoreCase(pomadas[j + 1].getNombre()) > 0) intercambiar = true;
                } else if (criterio == 2) {
                    if (pomadas[j].getPrecioPublico() > pomadas[j + 1].getPrecioPublico()) intercambiar = true;
                }
                if (intercambiar) {
                    Pomada temp = pomadas[j];
                    pomadas[j] = pomadas[j + 1];
                    pomadas[j + 1] = temp;
                }
            }
        }
        listarPomadas();
    }
    
}
