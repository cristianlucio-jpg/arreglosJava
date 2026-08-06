package ejercicio05RegistroUrbanizacion;

import java.util.Scanner;

/**
 * Clase registroUrbanizacion.
 * 
 * Objetivo: Registrar el número de casas por manzana en una urbanización.
 * 
 * Contenido temático:
 * - Arreglos bidimensionales: permiten almacenar valores en filas y columnas.
 * - Ciclos for anidados: recorren la estructura para lectura y escritura.
 * 
 * Ejemplo:
 * Ingrese urbanización con 2 manzanas y 3 casas → Resultado: listado de casas.
 * 
 * @author Cristian Alexis Lucio Narváez
 */
public class registroUrbanizacion {

    /**
     * Método principal que ejecuta el programa.
     * 
     * Este método solicita al usuario la cantidad de manzanas y casas,
     * luego registra los números de cada casa y finalmente muestra
     * el listado completo por manzanas.
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese cantidad de manzanas: ");
        int cantidadManzanas = teclado.nextInt();

        System.out.print("Ingrese cantidad de casas por manzana: ");
        int cantidadCasas = teclado.nextInt();
<<<<<<< HEAD:src/ejercicio05CasasPorManzana/casasPorManzana.java
        teclado.nextLine(); // limpiar buffer antes de leer Strings
=======
        teclado.nextLine(); // limpiar buffer antes de leer 
>>>>>>> 62e0ca5 (actualizacion completa del proyecto arreglosJava con ejercicios corregidos):src/ejercicio05RegistroUrbanizacion/registroUrbanizacion.java

        String[][] casasPorManzana = new String[cantidadManzanas][cantidadCasas];

        // Se leen las direcciones de cada casa
        for (int indiceManzana = 0; indiceManzana < cantidadManzanas; indiceManzana++) {
            for (int indiceCasa = 0; indiceCasa < cantidadCasas; indiceCasa++) {
                System.out.print("Ingrese dirección (Cl n / # n - n) de casa en manzana " 
                                 + (indiceManzana + 1) + ", casa " + (indiceCasa + 1) + ": ");
                casasPorManzana[indiceManzana][indiceCasa] = teclado.nextLine();
            }
        }

        // Se muestra el listado de casas por manzana
        System.out.println("Listado de casas por manzana:");
        for (int indiceManzana = 0; indiceManzana < cantidadManzanas; indiceManzana++) {
            System.out.print("Manzana " + (indiceManzana + 1) + ": ");
            for (int indiceCasa = 0; indiceCasa < cantidadCasas; indiceCasa++) {
                System.out.printf("\n"+casasPorManzana[indiceManzana][indiceCasa]);
            }
            System.out.println();
        }

        teclado.close(); // Buen hábito: cerrar el recurso Scanner
    }
}

