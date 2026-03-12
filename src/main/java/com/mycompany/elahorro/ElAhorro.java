package com.mycompany.elahorro;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class ElAhorro {
   
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        input.useLocale(java.util.Locale.US);
        Inventario elAhorro = new Inventario();
        
        int opcion = -1;
        
        do {
            JOptionPane.showMessageDialog(null, "¿Qué desea hacer? Escriba su respuesta en la consola:\n\n1. Registrar un medicamento.\n2. Eliminar un medicamento.\n4. Imprimir medicamentos de patente.\n5. Imprimir medicamentos genéricos.\n6. Imprimir resumen.\n7. Buscar.\n8. Ordenar por método de la burbuja e imprimir.\n9. Salir.", "GESTOR DE MEDICAMENTOS \"EL AHORRO\" v0.1", JOptionPane.PLAIN_MESSAGE);
            opcion = input.nextInt();
            input.nextLine();
            switch (opcion) {
                case 1 -> {
                    JOptionPane.showMessageDialog(null, "Escriba en la consola según corresponda:\n(1: Pastilla, 2: Jarabe, 3: Pomada).", "Ingrese el tipo de medicamento", JOptionPane.PLAIN_MESSAGE);
                    int tipo = input.nextInt();
                    input.nextLine();
                    if (tipo != 1 && tipo != 2 && tipo != 3) {
                        JOptionPane.showMessageDialog(null, "Tipo de medicamento inexistente.", "Entrada inválida", JOptionPane.ERROR_MESSAGE);
                        break;
                    }
                 
                    JOptionPane.showMessageDialog(null, "Inserte el nombre del medicamento.", "Registro", JOptionPane.PLAIN_MESSAGE);
                    String nombre = input.nextLine();
                    
                    JOptionPane.showMessageDialog(null, "Inserte el nombre del laboratorio.", "Registro", JOptionPane.PLAIN_MESSAGE);
                    String laboratorio = input.nextLine();
                    
                    JOptionPane.showMessageDialog(null, "Inserte si el medicamento es genérico (TRUE/FALSE).", "Registro", JOptionPane.PLAIN_MESSAGE);
                    String generico = input.nextLine(); 
                    boolean isGenerico = Boolean.parseBoolean(generico);
                    
                    JOptionPane.showMessageDialog(null, "Ingrese el código de barras.", "Registro", JOptionPane.PLAIN_MESSAGE);
                    String codigoDeBarras = input.nextLine();
                    
                    JOptionPane.showMessageDialog(null, "Ingrese el costo.", "Registro", JOptionPane.PLAIN_MESSAGE);
                    float costo = input.nextFloat();
                    input.nextLine();
                    
                    JOptionPane.showMessageDialog(null, "Ingrese el precio al público.", "Registro", JOptionPane.PLAIN_MESSAGE);
                    float precioAlPublico = input.nextFloat();
                    input.nextLine();
                    
                    JOptionPane.showMessageDialog(null, "Ingrese la fecha de fabricación.", "Registro", JOptionPane.PLAIN_MESSAGE);
                    String fechaDeFabricacion = input.nextLine();
                    
                    JOptionPane.showMessageDialog(null, "Ingrese la fecha de caducidad.", "Registro", JOptionPane.PLAIN_MESSAGE);
                    String fechaDeCaducidad = input.nextLine();
                    
                    switch (tipo) {
                        case 1 -> {
                            JOptionPane.showMessageDialog(null, "Ingrese el número de tabletas.", "Registro - Pastilla", JOptionPane.PLAIN_MESSAGE);
                            String numeroDeTabletas= input.nextLine();

                            JOptionPane.showMessageDialog(null, "Ingrese los miligramos.", "Registro - Pastilla", JOptionPane.PLAIN_MESSAGE);
                            String miligramos = input.nextLine();
                            
                            Pastilla nuevaP = new Pastilla(numeroDeTabletas, miligramos ,nombre, laboratorio, isGenerico, codigoDeBarras, costo, precioAlPublico, fechaDeFabricacion, fechaDeCaducidad); 
                            elAhorro.agregarMedicamento(nuevaP);
                        } 
                        case 2 -> {     
                            JOptionPane.showMessageDialog(null, "Inserte los mililitros.", "Registro - Jarabe", JOptionPane.PLAIN_MESSAGE);
                            String mililitrosFrasco = input.nextLine();
                            JOptionPane.showMessageDialog(null, "Inserte si contiene vaso dosificador (TRUE/FALSE).", "Registro - Jarabe", JOptionPane.PLAIN_MESSAGE);
                            String vasoDosificador = input.nextLine(); 
                            boolean boolVasoDosificador = Boolean.parseBoolean(vasoDosificador);
                            
                            Jarabe nuevoJ = new Jarabe(mililitrosFrasco, boolVasoDosificador, nombre, laboratorio, isGenerico, codigoDeBarras, costo, precioAlPublico, fechaDeFabricacion, fechaDeCaducidad); 
                            elAhorro.agregarMedicamento(nuevoJ);
                        }
                        case 3 -> { 
                            JOptionPane.showMessageDialog(null, "Inserte los gramos en el tubo.", "Registro - Pomada", JOptionPane.PLAIN_MESSAGE);
                            String gramosTubo = input.nextLine();
                            
                            Pomada nuevaP = new Pomada(gramosTubo, nombre, laboratorio, isGenerico, codigoDeBarras, costo, precioAlPublico, fechaDeFabricacion, fechaDeCaducidad);
                            elAhorro.agregarMedicamento(nuevaP);
                        }
                        default -> {
                            JOptionPane.showMessageDialog(null, "Opción no válida. Intente de nuevo.", "Entrada inválida", JOptionPane.ERROR_MESSAGE);
                        }
                    }
                }
                case 2 -> {
                    JOptionPane.showMessageDialog(null, "¿Qué tipo medicamento deseas eliminar?:\n\na. Pastilla\nb. Jarabe\nc. Pomada", "Eliminar", JOptionPane.PLAIN_MESSAGE);
                    String tipo = input.nextLine();
                    if (!tipo.equalsIgnoreCase("a") && !tipo.equalsIgnoreCase("b") && !tipo.equalsIgnoreCase("c")) {
                        JOptionPane.showMessageDialog(null, "Ingresa una opción válida.", "Error", JOptionPane.ERROR_MESSAGE);
                        break; 
                    }
                    
                    JOptionPane.showMessageDialog(null, "Ingresa el índice del medicamento a eliminar en la consola (revisa la lista previa).", "Eliminar", JOptionPane.PLAIN_MESSAGE);
                    elAhorro.listarMedicamentos(tipo);

                    int indice = input.nextInt();
                    input.nextLine();

                    int opc = JOptionPane.showOptionDialog(null, "¿Desea eliminar el registro?", "CONFIRMACIÓN", JOptionPane.DEFAULT_OPTION, JOptionPane.WARNING_MESSAGE, null, new String[]{"Eliminar", "Conservar"}, "Conservar");
                    if (opc != 0)  JOptionPane.showMessageDialog(null, "Operación cancelada.", "Información", JOptionPane.INFORMATION_MESSAGE);
                    else elAhorro.eliminarMedicamento(indice - 1);
                }
                
                case 3 -> {
                    String menuModificar = "Modificar un medicamento (con confirmacion):\n" +
                                           "a) Modificar el precio de una pastilla.\n" +
                                           "b) Modificar el precio de todas las pastillas (porcentaje del costo).\n" +
                                           "c) Modificar el precio de un jarabe.\n" +
                                           "d) Modificar el precio de todos los jarabes (porcentaje del costo).\n" +
                                           "e) Modificar el precio de una pomada.\n" +
                                           "f) Modificar el precio de todas las pomadas (porcentaje del costo).";
                    JOptionPane.showMessageDialog(null, menuModificar, "Modificar Precio", JOptionPane.PLAIN_MESSAGE);
                    String inciso = input.nextLine();

                    if (inciso.equalsIgnoreCase("a") || inciso.equalsIgnoreCase("c") || inciso.equalsIgnoreCase("e")) {
                        if (inciso.equalsIgnoreCase("a")) elAhorro.listarMedicamentos("a");
                        else if (inciso.equalsIgnoreCase("c")) elAhorro.listarMedicamentos("b");
                        else if (inciso.equalsIgnoreCase("e")) elAhorro.listarMedicamentos("c");
                        JOptionPane.showMessageDialog(null, "Ingresa el índice del medicamento.", "Modificar", JOptionPane.PLAIN_MESSAGE);
                        int indice = input.nextInt();
                        
                        JOptionPane.showMessageDialog(null, "Ingresa el nuevo precio.", "Modificar", JOptionPane.PLAIN_MESSAGE);
                        float nuevoPrecio = input.nextFloat();
                        input.nextLine();

                        int opc = JOptionPane.showOptionDialog(null, "¿Desea modificar el registro?", "CONFIRMACIÓN", JOptionPane.DEFAULT_OPTION, JOptionPane.WARNING_MESSAGE, null, new String[]{"Modificar", "Conservar"}, "Conservar");
                        if (opc != 0)  JOptionPane.showMessageDialog(null, "Operación cancelada.", "Información", JOptionPane.INFORMATION_MESSAGE);
                        else elAhorro.modificarPrecioMedicamento(indice - 1, nuevoPrecio);

                    } else if (inciso.equalsIgnoreCase("b") || inciso.equalsIgnoreCase("d") || inciso.equalsIgnoreCase("f")) {
                        JOptionPane.showMessageDialog(null, "Ingresa el porcentaje del costo a aumentar (ej. 15).", "Modificar Porcentaje", JOptionPane.PLAIN_MESSAGE);
                        float porcentaje = input.nextFloat();
                        input.nextLine();
 
                        int opc = JOptionPane.showOptionDialog(null, "¿Desea modificar los registros?", "CONFIRMACIÓN", JOptionPane.DEFAULT_OPTION, JOptionPane.WARNING_MESSAGE, null, new String[]{"Modificar", "Conservar"}, "Conservar");
                        if (opc != 0)  JOptionPane.showMessageDialog(null, "Operación cancelada.", "Información", JOptionPane.INFORMATION_MESSAGE);
                        else {
                            if (inciso.equalsIgnoreCase("b")) elAhorro.modificarPreciosPorcentaje(1, porcentaje);
                            else if (inciso.equalsIgnoreCase("d")) elAhorro.modificarPreciosPorcentaje(2, porcentaje);
                            else elAhorro.modificarPreciosPorcentaje(3, porcentaje);
                            JOptionPane.showMessageDialog(null, "Operación realizada con éxito", "Éxito", JOptionPane.INFORMATION_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Opción no válida.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }

                
                case 4 -> { 
                    JOptionPane.showMessageDialog(null, "Ingrese el tipo de medicamento (1: Pastilla, 2: Jarabe, 3: Pomada).", "Imprimir medicamentos de patente", JOptionPane.PLAIN_MESSAGE);
                    int tipo = input.nextInt();
                    input.nextLine();
                    if (tipo != 1 && tipo != 2 && tipo != 3) {
                        JOptionPane.showMessageDialog(null, "Tipo no válido.", "Error", JOptionPane.ERROR_MESSAGE);
                        break;
                    }
                    elAhorro.listarMedicamentos(false, tipo);
                }
                
                case 5 -> { 
                    JOptionPane.showMessageDialog(null, "Ingrese el tipo de medicamento (1: Pastilla, 2: Jarabe, 3: Pomada).", "Imprimir medicamentos de genéricos", JOptionPane.PLAIN_MESSAGE);
                    int tipo = input.nextInt();
                    input.nextLine();
                    if (tipo != 1 && tipo != 2 && tipo != 3) {
                        JOptionPane.showMessageDialog(null, "Tipo no válido.", "Error", JOptionPane.ERROR_MESSAGE);
                        break;
                    }
                    
                    elAhorro.listarMedicamentos(true, tipo);
                }
                
                case 6 -> {
                    JOptionPane.showMessageDialog(null, "Imprimir Resumen:\n\na) Resumen de medicamentos de patente.\nb) Resumen de medicamentos genéricos.", "Resumen", JOptionPane.PLAIN_MESSAGE);
                    String inciso = input.nextLine();

                    if (inciso.equalsIgnoreCase("a")) {
                        elAhorro.imprimirResumen(false);
                    } else if (inciso.equalsIgnoreCase("b")) {
                        elAhorro.imprimirResumen(true);
                    } else {
                        JOptionPane.showMessageDialog(null, "Opción no válida.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
                
                case 7 -> {
                    String menuBuscar = "a) Buscar un producto por nombre (formato amplio).\n" +
                                        "b) Buscar un producto por código de barras (formato amplio).\n" +
                                        "c) Buscar todos los medicamentos de un año en específico (formato compacto).\n" +
                                        "d) Buscar todos los medicamentos caducados (formato compacto).";
                    JOptionPane.showMessageDialog(null, menuBuscar, "Buscar", JOptionPane.PLAIN_MESSAGE);
                    String inciso = input.nextLine();

                    if (inciso.equalsIgnoreCase("a")) {
                        JOptionPane.showMessageDialog(null, "Ingresa el nombre del medicamento a buscar.", "Buscar por Nombre", JOptionPane.PLAIN_MESSAGE);
                        String nombre = input.nextLine();
                        elAhorro.buscarPorNombre(nombre);
                    } else if (inciso.equalsIgnoreCase("b")) {
                        JOptionPane.showMessageDialog(null, "Ingresa el código de barras a buscar.", "Buscar por Código", JOptionPane.PLAIN_MESSAGE);
                        String codigo = input.nextLine();
                        elAhorro.buscarPorCodigo(codigo);
                    } else if (inciso.equalsIgnoreCase("c")) {
                        JOptionPane.showMessageDialog(null, "Ingresa el año a buscar (ej. 2020).", "Buscar por Año", JOptionPane.PLAIN_MESSAGE);
                        String ano = input.nextLine();
                        elAhorro.buscarPorAno(ano);
                    } else if (inciso.equalsIgnoreCase("d")) {
                        elAhorro.buscarCaducados();
                    } else {
                        JOptionPane.showMessageDialog(null, "Opción no válida.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
                
                case 8 -> {
                    JOptionPane.showMessageDialog(null, "Ordenar por método de la burbuja e imprimir:\n\na) Pastillas\nb) Jarabes\nc) Pomadas", "Ordenar", JOptionPane.PLAIN_MESSAGE);
                    String inciso = input.nextLine();

                    if (inciso.equalsIgnoreCase("a") || inciso.equalsIgnoreCase("b") || inciso.equalsIgnoreCase("c")) {
                        JOptionPane.showMessageDialog(null, "Seleccione el criterio:\n1. Por nombre\n2. Por precio", "Criterio de orden", JOptionPane.PLAIN_MESSAGE);
                        int criterio = input.nextInt();
                        input.nextLine();

                        if (criterio == 1 || criterio == 2) {
                            if (inciso.equalsIgnoreCase("a")) elAhorro.ordenarBurbuja(criterio);
                            else if (inciso.equalsIgnoreCase("b")) elAhorro.ordenarBurbuja(criterio);
                            else elAhorro.ordenarBurbuja(criterio);
                        } else {
                            JOptionPane.showMessageDialog(null, "Criterio inválido.", "Error", JOptionPane.ERROR_MESSAGE);
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Opción inválida.", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
                
                case 9 -> {
                    int opc = JOptionPane.showOptionDialog(null, "¿Está seguro de que desea salir?", "Salir", JOptionPane.DEFAULT_OPTION, JOptionPane.WARNING_MESSAGE, null, new String[]{"Salir", "Reanudar programa"}, "Reanudar programa");
                    if (opc != 0) {
                        JOptionPane.showMessageDialog(null, "Operación cancelada.", "Información", JOptionPane.INFORMATION_MESSAGE);
                        opcion = -1;
                    }
                    else JOptionPane.showMessageDialog(null, "Operación realizada con éxito. ¡Hasta luego!", "Saliendo", JOptionPane.INFORMATION_MESSAGE);
                }
                default -> {
                    JOptionPane.showMessageDialog(null, "Esa opción no está en el menú.", "Entrada inválida", JOptionPane.ERROR_MESSAGE);
                    break;
                }
            }
            
        } while (opcion != 9);
    }
}