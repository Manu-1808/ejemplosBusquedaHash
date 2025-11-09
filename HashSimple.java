/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusquedaHash;

/**
 *
 * @author manufg
 */
public class HashSimple {

    public static void main(String[] args) {
        int[] tabla = new int[10];
        for (int i = 0; i < 10; i++) {
            tabla[i] = -1; // -1 = vacío
        }
        int[] datos = {25, 35, 15, 22, 42};

        for (int num : datos) {
            int indice = num % 10;
            if (tabla[indice] == -1) {
                tabla[indice] = num;
            } else {
                System.out.println("Colisión al insertar " + num + " en índice " + indice);
            }
        }

        System.out.println("Contenido de la tabla hash:");
        for (int i = 0; i < tabla.length; i++) {
            System.out.println("[" + i + "] → " + (tabla[i] == -1 ? "vacío" : tabla[i]));
        }
    }
}
