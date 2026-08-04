package ejercicio03;

import java.util.Scanner;

/**
 * Clase matrizDiagonal.
 * 
 * Objetivo: Mostrar la diagonal principal de una matrizNumeros cuadrada.
 * 
 * Contenido temático:
 * - Arreglos bidimensionales: permiten almacenar valores en filas y columnas.
 * - Ciclos for anidados: recorren la matrizNumeros para lectura de datos.
 * - Selección de elementos: acceso a la diagonal principal mediante índices iguales.
 * 
 * Ejemplo:
 * Ingrese matrizNumeros 3x3 → Resultado: elementos [0][0], [1][1], [2][2].
 * 
 * @author Cristian Alexis Lucio Narváez
 */
public class matrizDiagonal {

    /**
     * Método principal que ejecuta el programa.
     * 
     * Este método solicita al usuario el tamaño de la matriz cuadrada,
     * luego lee sus elementos (pueden ser decimales, enteros o ambos) 
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese el tamaño de la matriz: ");
        int tamanioMatriz = teclado.nextInt();

        double[][] matrizNumeros = new double[tamanioMatriz][tamanioMatriz];
       
       // Se leen los elementos de la matrizNumeros
        for (int fila = 0; fila < tamanioMatriz; fila++) {
              System.out.println("numero [decimal(,)/ entero]");
            for (int columna = 0; columna < tamanioMatriz; columna++) {
                System.out.print("Ingrese elemento [" + fila + "][" + columna + "]: ");
                matrizNumeros[fila][columna] = teclado.nextDouble();
            }
        }

        // Se muestra la diagonal principal
        System.out.println("Diagonal principal:");
        for (int fila = 0; fila < tamanioMatriz; fila++) {
            System.out.print(matrizNumeros[fila][fila] + " ");
        }

        teclado.close(); // Buen hábito: cerrar el recurso Scanner
    }
}
