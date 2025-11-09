/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusquedaHash;

/**
 *
 * @author manufg
 */
import java.util.*;

public class HashEncadenamiento {

    public static void main(String[] args) {
        // Tabla hash: cada posición tiene una lista
        int TAM = 5;
        LinkedList<String>[] tabla = new LinkedList[TAM];
        for (int i = 0; i < TAM; i++) {
            tabla[i] = new LinkedList<>();
        }

        // Insertar elementos
        String[] nombres = {"Ana", "Luis", "Pedro", "Luz", "Juan", "Marta", "Leo"};

        for (String nombre : nombres) {
            int indice = Math.abs(nombre.hashCode() % TAM);
            tabla[indice].add(nombre);
        }

        // Mostrar la tabla hash
        System.out.println("Tabla hash con encadenamiento:");
        for (int i = 0; i < TAM; i++) {
            System.out.println("[" + i + "] → " + tabla[i]);
        }

        // Búsqueda
        String buscar = "Juan";
        int indiceBusqueda = Math.abs(buscar.hashCode() % TAM);
        if (tabla[indiceBusqueda].contains(buscar)) {
            System.out.println(buscar + " encontrado en índice " + indiceBusqueda);
        } else {
            System.out.println(buscar + " no se encuentra en la tabla.");
        }
    }
}
