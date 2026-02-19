package com.mycompany.elahorro;
import java.util.Scanner;

public class ElAhorro {
   
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        input.useLocale(java.util.Locale.US);
        Inventario elAhorro = new Inventario();
        
        int opcion = -1;
        
        do {
            System.out.println("-------------FARMACIA \"EL AHORRO\": GESTOR DE MEDICAMENTOS v0.1-------------");
            System.out.println("1. Registrar un medicamento\n2. Eliminar un medicamento\n4. Imprimir medicamentos de patente\n5. Imprimir medicamentos genericos\n6. Imprimir Resumen\n7. Buscar\n8. Ordenar por método de la Burbuja e Imprimir.\n9. Salir");
            opcion = input.nextInt();
            input.nextLine();
            switch (opcion) {
                case 1 -> {
                    System.out.println("Ingrese el tipo de medicamento (1: Pastilla, 2: Jarabe, 3: Pomada)");
                    int tipo = input.nextInt();
                    input.nextLine();
                    if (tipo != 1 && tipo != 2 && tipo != 3) {
                        System.out.println("Tipo no valido");
                        break;
                    }
                    
                    System.out.println("Inserte el nombre del medicamento:");
                    String nombre = input.nextLine();
                    System.out.println("Inserte el nombre del laboratorio:");
                    String laboratorio = input.nextLine();
                    System.out.println("Inserte si el medicamento es generico (TRUE/FALSE)");
                    String generico = input.nextLine(); 
                    boolean isGenerico = Boolean.parseBoolean(generico);
                    System.out.println("Ingrese el codigo de barras:");
                    String codigoDeBarras = input.nextLine();
                    System.out.println("Ingrese el costo:");
                    float costo = input.nextFloat();
                    input.nextLine();
                    System.out.println("Ingrese el precio al publico:");
                    float precioAlPublico = input.nextFloat();
                    input.nextLine();
                    System.out.println("Ingrese la fecha de fabricacion:");
                    String fechaDeFabricacion = input.nextLine();
                    System.out.println("Ingrese la fecha de caducidad:");
                    String fechaDeCaducidad = input.nextLine();
                    
                    switch (tipo) {
                        case 1 -> {
                            Pastilla nuevaP = new Pastilla(); // Creas el objeto temporal

                            nuevaP.setNombre(nombre);
                            nuevaP.setLaboratorio(laboratorio);
                            nuevaP.setGenerico(isGenerico);
                            nuevaP.setCodigoDeBarras(codigoDeBarras);
                            nuevaP.setPrecioPublico(precioAlPublico);
                            nuevaP.setCosto(costo);
                            nuevaP.setFechaFabricacion(fechaDeFabricacion);
                            nuevaP.setFechaCaducidad(fechaDeCaducidad);


                            System.out.println("Ingrese el numero de tabletas:");
                            nuevaP.setNumeroDeTabletas(input.nextLine());
                            System.out.println("Ingrese los miligramos:");
                            nuevaP.setMiligramos(input.nextLine());

                            elAhorro.agregarPastilla(nuevaP);
                        } 
                        case 2 -> {
                            Jarabe nuevoJ = new Jarabe(); 

                            nuevoJ.setNombre(nombre);
                            nuevoJ.setLaboratorio(laboratorio);
                            nuevoJ.setGenerico(isGenerico);
                            nuevoJ.setCodigoDeBarras(codigoDeBarras);
                            nuevoJ.setPrecioPublico(precioAlPublico);
                            nuevoJ.setCosto(costo);
                            nuevoJ.setFechaFabricacion(fechaDeFabricacion);
                            nuevoJ.setFechaCaducidad(fechaDeCaducidad);
                           
                            System.out.println("Inserte los mililitros");
                            nuevoJ.setMililitrosFrasco(input.nextLine());
                            System.out.println("Inserte si contiene vaso dosificador (TRUE/FALSE)");
                            String vasoDosificador = input.nextLine(); 
                            boolean boolVasoDosificador = Boolean.parseBoolean(vasoDosificador);
                            nuevoJ.setTieneFrascoDosificador(boolVasoDosificador);
                            elAhorro.agregarJarabe(nuevoJ);
                        }
                        case 3 -> { 
                            Pomada nuevaP = new Pomada(); 

                            nuevaP.setNombre(nombre);
                            nuevaP.setLaboratorio(laboratorio);
                            nuevaP.setGenerico(isGenerico);
                            nuevaP.setCodigoDeBarras(codigoDeBarras);
                            nuevaP.setPrecioPublico(precioAlPublico);
                            nuevaP.setCosto(costo);
                            nuevaP.setFechaFabricacion(fechaDeFabricacion);
                            nuevaP.setFechaCaducidad(fechaDeCaducidad);
                            
                            System.out.println("Inserte los gramos en el tubo");
                            nuevaP.setGramosTubo(input.nextLine());
                            elAhorro.agregarPomada(nuevaP);
                        }
                        default -> System.out.println("Opcion no valida. Intente de nuevo.");
                    }
                }
                case 2 -> {
                    System.out.println("Que tipo medicamento deseas eliminar?");
                    System.out.println("a. Pastilla\nb.Jarabe\nc. Pomada");
                    String tipo = input.nextLine();

                    if (!tipo.equalsIgnoreCase("a") && !tipo.equalsIgnoreCase("b") && !tipo.equalsIgnoreCase("c")) {
                        System.out.println("Ingresa una opcion valida.");
                        break; 
                    }

                    if (tipo.equalsIgnoreCase("a")) {
                        System.out.println("Ingresa el indice de la pastilla a eliminar");
                        elAhorro.listarPastillas();
                    } else if (tipo.equalsIgnoreCase("b")) {
                        System.out.println("Ingresa el indice del jarabe a eliminar");
                        elAhorro.listarJarabes();
                    } else {
                        System.out.println("Ingresa el indice de la pomada a eliminar");
                        elAhorro.listarPomadas();
                    }

                    int indice = input.nextInt();
                    input.nextLine();

                    System.out.println("Desea continuar? (S/N)");
                    char confirmar = input.next().charAt(0);
                    input.nextLine(); 

                    if (confirmar == 'N' || confirmar == 'n') {
                        System.out.println("Operacion cancelada");
                    } else {
                        if (tipo.equalsIgnoreCase("a")) elAhorro.eliminarPastilla(indice - 1);
                        else if (tipo.equalsIgnoreCase("b")) elAhorro.eliminarJarabe(indice - 1);
                        else if (tipo.equalsIgnoreCase("c")) elAhorro.eliminarPomada(indice - 1);
                    }
                }
                
                case 3 -> {
                    System.out.println("Modificar un medicamento (con confirmacion):");
                    System.out.println("a) Modificar el precio de una pastilla.");
                    System.out.println("b) Modificar el precio de todas las pastillas (porcentaje del costo).");
                    System.out.println("c) Modificar el precio de un jarabe.");
                    System.out.println("d) Modificar el precio de todos los jarabes (porcentaje del costo).");
                    System.out.println("e) Modificar el precio de una pomada.");
                    System.out.println("f) Modificar el precio de todas las pomadas (porcentaje del costo).");
                    String inciso = input.nextLine();

                    if (inciso.equalsIgnoreCase("a") || inciso.equalsIgnoreCase("c") || inciso.equalsIgnoreCase("e")) {

                        if (inciso.equalsIgnoreCase("a")) elAhorro.listarPastillas();
                        else if (inciso.equalsIgnoreCase("c")) elAhorro.listarJarabes();
                        else elAhorro.listarPomadas();

                        System.out.println("Ingresa el indice del medicamento:");
                        int indice = input.nextInt();
                        System.out.println("Ingresa el nuevo precio:");
                        float nuevoPrecio = input.nextFloat();
                        input.nextLine();

                        System.out.println("Desea continuar? (S/N)");
                        char confirmar = input.next().charAt(0);
                        input.nextLine();

                        if (confirmar == 'N' || confirmar == 'n') {
                            System.out.println("Operacion cancelada");
                        } else {
                            if (inciso.equalsIgnoreCase("a")) elAhorro.modificarPrecioPastilla(indice - 1, nuevoPrecio);
                            else if (inciso.equalsIgnoreCase("c")) elAhorro.modificarPrecioJarabe(indice - 1, nuevoPrecio);
                            else elAhorro.modificarPrecioPomada(indice - 1, nuevoPrecio);
                        }

                    } else if (inciso.equalsIgnoreCase("b") || inciso.equalsIgnoreCase("d") || inciso.equalsIgnoreCase("f")) {

                        System.out.println("Ingresa el porcentaje del costo a aumentar (ej. 15):");
                        float porcentaje = input.nextFloat();
                        input.nextLine();

                        System.out.println("Desea continuar? (S/N)");
                        char confirmar = input.next().charAt(0);
                        input.nextLine();

                        if (confirmar == 'N' || confirmar == 'n') {
                            System.out.println("Operacion cancelada");
                        } else {
                            if (inciso.equalsIgnoreCase("b")) elAhorro.modificarPrecioPastillasPorcentaje(porcentaje);
                            else if (inciso.equalsIgnoreCase("d")) elAhorro.modificarPrecioJarabesPorcentaje(porcentaje);
                            else elAhorro.modificarPrecioPomadasPorcentaje(porcentaje);
                        }
                    } else {
                        System.out.println("Opcion no valida.");
                    }
                }

                
                case 4 -> { 
                    System.out.println("Ingrese el tipo de medicamento (1: Pastilla, 2: Jarabe, 3: Pomada)");
                    int tipo = input.nextInt();
                    input.nextLine();
                    if (tipo != 1 && tipo != 2 && tipo != 3) {
                        System.out.println("Tipo no valido");
                        break;
                    }
                    
                    switch (tipo) {
                        case 1-> {
                            elAhorro.listarPastillas(false);
                        }
                        case 2-> {
                            elAhorro.listarJarabes(false);
                        }
                        case 3 -> {
                            elAhorro.listarPomadas(false);
                        }
                    }
                   
                }
                
                case 5 -> { 
                    System.out.println("Ingrese el tipo de medicamento (1: Pastilla, 2: Jarabe, 3: Pomada)");
                    int tipo = input.nextInt();
                    input.nextLine();
                    if (tipo != 1 && tipo != 2 && tipo != 3) {
                        System.out.println("Tipo no valido");
                        break;
                    }
                    
                    switch (tipo) {
                        case 1-> {
                            elAhorro.listarPastillas(true);
                        }
                        case 2-> {
                            elAhorro.listarJarabes(true);
                        }
                        case 3 -> {
                            elAhorro.listarPomadas(true);
                        }
                    }
                   
                }
                
                case 6 -> {
                    System.out.println("Imprimir Resumen:");
                    System.out.println("a) Resumen de medicamentos de Patente.");
                    System.out.println("b) Resumen de medicamentos Genericos.");
                    String inciso = input.nextLine();

                    if (inciso.equalsIgnoreCase("a")) {
                        elAhorro.imprimirResumen(false);
                    } else if (inciso.equalsIgnoreCase("b")) {
                        elAhorro.imprimirResumen(true);
                    } else {
                        System.out.println("Opcion no valida.");
                    }
                }
                
                case 7 -> {
                    System.out.println("Buscar:");
                    System.out.println("a) Buscar un producto por nombre (formato amplio).");
                    System.out.println("b) Buscar un producto por codigo de barras (formato amplio).");
                    System.out.println("c) Buscar todos los medicamentos de un año en especifico (formato compacto).");
                    System.out.println("d) Buscar todos los medicamentos caducados (formato compacto).");
                    String inciso = input.nextLine();

                    if (inciso.equalsIgnoreCase("a")) {
                        System.out.println("Ingresa el nombre del medicamento a buscar:");
                        String nombre = input.nextLine();
                        elAhorro.buscarPorNombre(nombre);
                    } else if (inciso.equalsIgnoreCase("b")) {
                        System.out.println("Ingresa el codigo de barras a buscar:");
                        String codigo = input.nextLine();
                        elAhorro.buscarPorCodigo(codigo);
                    } else if (inciso.equalsIgnoreCase("c")) {
                        System.out.println("Ingresa el año a buscar (ej. 2020):");
                        String ano = input.nextLine();
                        elAhorro.buscarPorAno(ano);
                    } else if (inciso.equalsIgnoreCase("d")) {
                        System.out.println("Ingresa la fecha actual (YYYY-MM-DD) para verificar caducidad:");
                        String fechaActual = input.nextLine();
                        elAhorro.buscarCaducados(fechaActual);
                    } else {
                        System.out.println("Opcion no valida.");
                    }
                }
                
                case 8 -> {
                    System.out.println("Ordenar por metodo de la Burbuja e Imprimir:");
                    System.out.println("a) Pastillas");
                    System.out.println("b) Jarabes");
                    System.out.println("c) Pomadas");
                    String inciso = input.nextLine();

                    if (inciso.equalsIgnoreCase("a") || inciso.equalsIgnoreCase("b") || inciso.equalsIgnoreCase("c")) {
                        System.out.println("Seleccione el criterio:");
                        System.out.println("1. Por nombre");
                        System.out.println("2. Por precio");
                        int criterio = input.nextInt();
                        input.nextLine();

                        if (criterio == 1 || criterio == 2) {
                            if (inciso.equalsIgnoreCase("a")) elAhorro.ordenarPastillasBurbuja(criterio);
                            else if (inciso.equalsIgnoreCase("b")) elAhorro.ordenarJarabesBurbuja(criterio);
                            else elAhorro.ordenarPomadasBurbuja(criterio);
                        } else {
                            System.out.println("Criterio invalido.");
                        }
                    } else {
                        System.out.println("Opcion invalido.");
                    }
                }
                
                case 9 -> {
                    System.out.println("Esta seguro de que desea salir? (S/N)");
                    char confirmar = input.next().charAt(0);
                    if (confirmar == 'N' || confirmar == 'n') {
                        System.out.println("Operacion cancelada");
                        opcion = -1;
                    } else System.out.println("Operacion realizada con exito");
                }
            }
            
        } while (opcion != 9);
    }
}
