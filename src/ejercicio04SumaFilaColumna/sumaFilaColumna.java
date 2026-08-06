package ejercicio04SumaFilaColumna;

import java.util.Scanner;

/**
 * Clase sumaFilaColumna.
 * 
 * Objetivo: Calcular la suma de cada fila y columna de una matriz.
 * 
 * Contenido temático:
 * - Arreglos bidimensionales: permiten almacenar valores en indiceFila y indiceColumna.
 * - Ciclos for anidados: recorren la matriz para lectura y cálculo.
 * - Acumuladores: suman los valores de cada fila y columna.
 * 
 * Ejemplo:
 * Ingrese matriz 2x2 → Resultado: suma de fila y columna.
 * 
 * @author Cristian Alexis Lucio Narváez
 */
public class sumaFilaColumna {

    /**
     * Método principal que ejecuta el programa.
     * 
     * Este método solicita al usuario las dimensiones de la matriz,
     * luego lee sus elementos y finalmente calcula la suma de cada
     * indiceFila y de cada columna.
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el tamaño de la fila: ");
        int longitudFila = teclado.nextInt();

        System.out.print("Ingrese el tamaño columna: ");
        int longitudColumna = teclado.nextInt();

        double[][] matrizNumerica = new double[longitudFila][longitudColumna];

        // Se leen los elementos de la matriz
        System.out.print("Ingrese elementos de la matriz: ");
        System.out.println("numero [decimal(,)/ entero]");
        for (int indiceFila = 0; indiceFila < longitudFila; indiceFila++) {
            for (int indiceColumna = 0; indiceColumna < longitudFila; indiceColumna++) {
               System.out.print("Valor en [fila " + (indiceFila+1) 
               + ", columna " + (indiceColumna+1) + "]: ");
                matrizNumerica[indiceFila][indiceColumna] = teclado.nextDouble();
            }
        }

        // Se calcula y muestra la suma de cada fila
        for (int indiceFila = 0; indiceFila < longitudFila; indiceFila++) {
            double sumaFila = 0;
            for (int indiceColumna = 0; indiceColumna < longitudFila; indiceColumna++) {
                sumaFila += matrizNumerica[indiceFila][indiceColumna];
            }
            System.out.printf("Suma fila %d: %.2f%n", (indiceFila+1), sumaFila);
        }

        // Se calcula y muestra la suma de cada columnas
        for (int indiceColumna = 0; indiceColumna < longitudFila; indiceColumna++) {
            double sumaColumna = 0;
            for (int indiceFila = 0; indiceFila < longitudFila; indiceFila++) {
                sumaColumna += matrizNumerica[indiceFila][indiceColumna];
            }
           System.out.printf("Suma columna %d: %.2f%n", (indiceColumna+1), sumaColumna);
        }

        teclado.close(); // Buen hábito: cerrar el recurso Scanner
    }
}
