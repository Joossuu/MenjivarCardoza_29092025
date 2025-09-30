/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package menjivarcardoza_29092025;

/**
 *
 * @author UFG
 */
public class BuscarBinarios {

 
    public int buscarEnterArray(int[] arreglo, int valorBuscado) {
        int inicio = 0;
        int fin = arreglo.length - 1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;

            if (arreglo[medio] == valorBuscado) {
                return medio;
            } else if (arreglo[medio] < valorBuscado) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return -1; 
    }


    public void buscarEnteroMatriz(int[][] matriz, int objetivo) {
        int filas = matriz.length;
        int columnas = matriz[0].length;

        int inicio = 0;
        int fin = (filas * columnas) - 1;

        while (inicio <= fin) {
            int medio = (inicio + fin) / 2;
            int f = medio / columnas;
            int c = medio % columnas;

            if (matriz[f][c] == objetivo) {
                System.out.println("En la matriz, el elemento encontrado está en la posición [" + f + "][" + c + "]");
                return; 
            } else if (matriz[f][c] < objetivo) {
                inicio = medio + 1;
            } else {
                fin = medio - 1;
            }
        }


        System.out.println("El elemento buscado no ha sido encontrado en la matriz");
    }
}
