package ejercicio01VectorInvertido;

import java.util.Scanner;

/**
 * Clase invertirVector.
 * 
 * Objetivo: Invertir los elementos de un vector.
 * 
 * Contenido temático:
 * - Arreglos unidimensionales: permiten almacenar múltiples valores.
 * - Ciclos for: recorren los elementos para lectura y escritura.
 * 
 * Ejemplo:
 * Ingrese: [1, 2, 3] → Resultado: [3, 2, 1]
 * 
 * @author Cristian Alexis Lucio Narváez
 */
public class vectorInvertido {

    /**
     * Método principal que ejecuta el programa.
     * 
     * Este método solicita al usuario la cantidad de elementos,
     * luego lee cada uno de ellos y finalmente muestra el vector
     * en orden inverso.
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

        // Se muestran los elementos en orden inverso
        System.out.println("Vector invertido:");
        for (int indiceElemento = cantidadElementos - 1; indiceElemento >= 0; indiceElemento--) {
            System.out.print(vector[indiceElemento] + " ");
        }

        teclado.close(); // Buen hábito: cerrar el recurso Scanner
    }
}
