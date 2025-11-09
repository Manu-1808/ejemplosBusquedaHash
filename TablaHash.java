/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusquedaHash;

/**
 *
 * @author manufg
 */
public class TablaHash {
    private Integer[] tabla;
    private int tamaño;

    public TablaHash(int tamaño) {
        this.tamaño = tamaño;
        this.tabla = new Integer[tamaño];
    }

    // Función hash
    private int hash(int clave) {
        return clave % tamaño;
    }

    // Insertar con sondeo lineal
    public void insertar(int clave) {
        int indice = hash(clave);
        int intentos = 0;

        while (tabla[indice] != null && intentos < tamaño) {
            indice = (indice + 1) % tamaño; // siguiente posición
            intentos++;
        }

        if (intentos < tamaño) {
            tabla[indice] = clave;
            System.out.println("Insertado " + clave + " en índice " + indice);
        } else {
            System.out.println("Tabla llena. No se pudo insertar " + clave);
        }
    }

    // Buscar
    public boolean buscar(int clave) {
        int indice = hash(clave);
        int intentos = 0;

        while (tabla[indice] != null && intentos < tamaño) {
            if (tabla[indice].equals(clave)) return true;
            indice = (indice + 1) % tamaño;
            intentos++;
        }
        return false;
    }

    // Eliminar
    public void eliminar(int clave) {
        int indice = hash(clave);
        int intentos = 0;

        while (tabla[indice] != null && intentos < tamaño) {
            if (tabla[indice].equals(clave)) {
                tabla[indice] = null;
                System.out.println("Eliminado " + clave + " del índice " + indice);
                return;
            }
            indice = (indice + 1) % tamaño;
            intentos++;
        }
        System.out.println("Clave " + clave + " no encontrada.");
    }

    // Mostrar tabla
    public void mostrar() {
        System.out.println("Tabla Hash:");
        for (int i = 0; i < tamaño; i++) {
            System.out.println("[" + i + "] → " + (tabla[i] == null ? "vacío" : tabla[i]));
        }
    }

    // Programa principal
    public static void main(String[] args) {
        TablaHash th = new TablaHash(7);
        th.insertar(10);
        th.insertar(17);
        th.insertar(24);
        th.insertar(31);
        th.insertar(38); // colisiones
        th.mostrar();

        System.out.println("\nBuscar 24: " + th.buscar(24));
        System.out.println("Buscar 50: " + th.buscar(50));

        th.eliminar(17);
        th.mostrar();
    }
}

