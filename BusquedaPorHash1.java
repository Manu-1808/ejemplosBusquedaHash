/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusquedaHash;

import java.util.HashMap;

/**
 *
 * @author manufg
 */
public class BusquedaPorHash1 {
    public static void main(String[] args) {
 
        HashMap<Integer, String> estudiantes = new HashMap<>();

        estudiantes.put(101, "Ana");
        estudiantes.put(102, "Luis");
        estudiantes.put(103, "María");
        estudiantes.put(104, "Carlos");

        System.out.println("Lista de estudiantes:");
        for (Integer clave : estudiantes.keySet()) {
            System.out.println("Matrícula: " + clave + " | Nombre: " + estudiantes.get(clave));
        }

        System.out.println("\n Búsqueda por matrícula");
        int matriculaBuscada = 102;

        if (estudiantes.containsKey(matriculaBuscada)) {
            System.out.println("Estudiante encontrado: " + estudiantes.get(matriculaBuscada));
        } else {
            System.out.println("No se encontró la matrícula " + matriculaBuscada);
        }
    }
}
