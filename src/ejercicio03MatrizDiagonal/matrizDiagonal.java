package ejercicio03MatrizDiagonal;

import java.util.Scanner;

/**
 * Clase matrizDiagonal.
 * 
 * Objetivo: Mostrar la diagonal principal de una matrizNumerica cuadrada.
 * 
 * Contenido temático:
 * - Arreglos bidimensionales: permiten almacenar valores en filas y columnas.
 * - Ciclos for anidados: recorren la matriz para lectura de datos.
 * - Selección de elementos: acceso a la diagonal principal mediante índices iguales.
 * 
 * Ejemplo:
 * Ingrese matrizNumerica 3x3 → Resultado: elementos indiceFila 1 indiceColumna 1, indiceFila 2 indiceColumna 2, indiceFila 3 indiceColumna 3.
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

        System.out.print("Ingrese el tamaño de la matriz cuadrada: ");

        int tamanioMatriz = teclado.nextInt();

        double[][] matrizNumerica = new double[tamanioMatriz][tamanioMatriz];
       
       // Se leen los elementos de la matriz
       System.out.print("Ingrese elementos de la matriz: ");
       System.out.println("numero [decimal(,)/ entero]");
        for (int indiceFila = 0; indiceFila < tamanioMatriz; indiceFila++) {
            for (int indiceColumna = 0; indiceColumna < tamanioMatriz; indiceColumna++) {
               System.out.print("Valor en [fila " + (indiceFila + 1) 
               + ", columna " + (indiceColumna + 1) + "]: ");
                matrizNumerica[indiceFila][indiceColumna] = teclado.nextDouble();
            }
        }

        // Se muestra la diagonal principal
        System.out.println("\nDiagonal principal:");
        for (int indiceFila = 0; indiceFila < tamanioMatriz; indiceFila++) {
            System.out.print(matrizNumerica[indiceFila][indiceFila] + " ");
        }

        teclado.close(); // Buen hábito: cerrar el recurso Scanner
    }
}
