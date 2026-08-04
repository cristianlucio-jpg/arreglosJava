package ejercicio04;

import java.util.Scanner;

/**
 * Clase sumarFilasColumnas.
 * 
 * Objetivo: Calcular la suma de cada fila y columna de una matrizNumeros.
 * 
 * Contenido temático:
 * - Arreglos bidimensionales: permiten almacenar valores en fila y columna.
 * - Ciclos for anidados: recorren la matriz para lectura y cálculo.
 * - Acumuladores: suman los valores de cada fila y columna.
 * 
 * Ejemplo:
 * Ingrese matrizNumeros 2x2 → Resultado: suma de fila y columna.
 * 
 * @author Cristian Alexis Lucio Narváez
 */
public class sumaFilaColumna {

    /**
     * Método principal que ejecuta el programa.
     * 
     * Este método solicita al usuario las dimensiones de la matriz,
     * luego lee sus elementos y finalmente calcula la suma de cada
     * fila y de cada columna.
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el tamaño de la fila: ");
        int cantidadFilas = teclado.nextInt();

        System.out.print("Ingrese el tamaño columna: ");
        int cantidadColumnas = teclado.nextInt();

        double[][] matrizNumeros = new double[cantidadFilas][cantidadColumnas];

       

        // Se leen los elementos de la matrizNumeros
        for (int fila = 0; fila < cantidadFilas; fila++) {
             System.out.println("numero [decimal(,)/ entero]");
            for (int columna = 0; columna < cantidadColumnas; columna++) {
                System.out.print("Ingrese elemento [" + fila + "][" + columna + "]: ");
                matrizNumeros[fila][columna] = teclado.nextDouble();
            }
        }

        // Se calcula y muestra la suma de cada fila
        for (int fila = 0; fila < cantidadFilas; fila++) {
            double sumaFila = 0;
            for (int columna = 0; columna < cantidadColumnas; columna++) {
                sumaFila += matrizNumeros[fila][columna];
            }
            System.out.println("Suma fila " + fila + ": " + sumaFila);
        }

        // Se calcula y muestra la suma de cada cantidadColumnas
        for (int columna = 0; columna < cantidadColumnas; columna++) {
            double sumaColumna = 0;
            for (int fila = 0; fila < cantidadFilas; fila++) {
                sumaColumna += matrizNumeros[fila][columna];
            }
            System.out.println("Suma columna " + columna + ": " + sumaColumna);
        }

        teclado.close(); // Buen hábito: cerrar el recurso Scanner
    }
}
