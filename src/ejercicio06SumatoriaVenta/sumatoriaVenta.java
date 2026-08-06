package ejercicio06SumatoriaVenta;

import java.util.Scanner;

/**
 * Clase sumatoriaVenta.
 * 
 * Objetivo: Registrar ventas de varias tiendas y calcular el total.
 * 
 * Contenido temático:
 * - Arreglos bidimensionales: permiten almacenar ventas por tienda y día.
 * - Ciclos for anidados: recorren la matriz para lectura y acumulación.
 * - Acumuladores: suman los valores para obtener el total.
 * 
 * Ejemplo:
 * Ingrese ventas de 2 tiendas en 3 días → Resultado: total de ventas.
 * 
 * @author Cristian Alexis Lucio Narváez
 */
public class sumatoriaVenta {

    /**
     * Método principal que ejecuta el programa.
     * 
     * Este método solicita al usuario la cantidad de tiendas y días,
     * luego registra las ventas y finalmente calcula el total acumulado.
     * 
     * @param args argumentos de línea de comandos
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);

        System.out.print("Ingrese cantidad de tiendas: ");
        int cantidadTiendas = teclado.nextInt();

        System.out.print("Ingrese cantidad de días: ");
        int cantidadDias = teclado.nextInt();

        double[][] ventas = new double[cantidadTiendas][cantidadDias];

        // Se leen las ventas por tienda y día
        for (int indiceTienda = 0; indiceTienda < cantidadTiendas; indiceTienda++) {
<<<<<<< HEAD:src/ejercicio06VentasTiendas/ventaTienda.java
            for (int indiceDia = 0; indiceDia < cantidadDias; indiceDia++) {
                System.out.print("Ingrese venta de cantidadTiendas " + (indiceTienda + 1) + " en día " + (indiceDia + 1) + ": ");
=======
            for (int indiceDia = 0; indiceDia < cantidadDia; indiceDia++) {
                System.out.print("Ingrese  valor venta de tienda " 
                + (indiceTienda + 1) + " en día " + (indiceDia + 1) + ": ");
>>>>>>> 62e0ca5 (actualizacion completa del proyecto arreglosJava con ejercicios corregidos):src/ejercicio06SumatoriaVenta/sumatoriaVenta.java
                ventas[indiceTienda][indiceDia] = teclado.nextDouble();
            }
        }

        // Se calcula el total de ventas
        double totalVentas = 0;
        for (int indiceTienda = 0; indiceTienda < cantidadTiendas; indiceTienda++) {
            for (int indiceDia = 0; indiceDia < cantidadDias; indiceDia++) {
                totalVentas += ventas[indiceTienda][indiceDia];
            }
        }

        // Se muestra el resultado final
        System.out.println("El total de ventas es: $" + totalVentas);

        teclado.close(); // Buen hábito: cerrar el recurso Scanner
    }
}

