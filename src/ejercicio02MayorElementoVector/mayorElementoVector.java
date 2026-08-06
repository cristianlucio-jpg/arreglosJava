package ejercicio02;

import java.util.Scanner;

/**
 * Clase mayorElementoVector.
 * 
 * Objetivo: Encontrar el mayor elemento de un vector.
 * 
 * Contenido temático:
 * - Arreglos unidimensionales: permiten almacenar múltiples valores.
 * - Ciclos for: recorren los elementos para lectura y comparación.
 * - Comparaciones: determinan el mayorElemento valor.
 * 
 * Ejemplo:
 * Ingrese: [4, 9, 2] → Resultado: 9
 * 
 * @author Cristian Alexis Lucio Narváez
 */
public class mayorElementoVector {

    /**
     * Método principal que ejecuta el programa.
     * 
     * Este método solicita al usuario la cantidad de elementos,
     * luego lee cada uno de ellos, recorre el vector y determina
     * cuál es el mayor valor ingresado.
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de elementos del arreglo: ");
        int cantidadElementos = teclado.nextInt();

        double[] vector = new double[cantidadElementos];

        System.out.println("numero [decimal(,)/ entero]");

        // Se leen los elementos y se almacenan en el vector
        for (int indiceElemento = 0; indiceElemento < cantidadElementos; indiceElemento++) {
            System.out.print("Ingrese elemento " + (indiceElemento + 1) + ": ");
            vector[indiceElemento] = teclado.nextDouble();
        }

        // Se inicializa el mayor con el primer elemento
        double mayorElemento = vector[0];

        // Se recorre el vector comparando cada elemento
        for (int indiceElemento = 1; indiceElemento < cantidadElementos; indiceElemento++) {
            if (vector[indiceElemento] > mayorElemento) {
                mayorElemento = vector[indiceElemento];
            }
        }

        // Se muestra el resultado final
        System.out.println("El mayor elemento es: " + mayorElemento);

        teclado.close(); // Buen hábito: cerrar el recurso Scanner
    }
}


