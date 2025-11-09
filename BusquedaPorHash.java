/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusquedaHash;

/**
 *
 * @author manufg
 */
public class BusquedaPorHash {
    public static void main(String[] args) {
        System.out.println("------- Estudiantes -------");
        
        TablaHash1 estudiantes = new TablaHash1(7, 3);

        System.out.println("\nEstudiantes registrados\n");
        estudiantes.insertar("Juan", new Estudiante(20, "Sistemas"));
        estudiantes.insertar("Alfredo", new Estudiante(22, "Mecatronica"));
        estudiantes.insertar("Pedro", new Estudiante(21, "Industrial"));
        estudiantes.insertar("Emma", new Estudiante(23, "Gestión"));
        estudiantes.insertar("Jaime", new Estudiante(23, "Turismo"));
        
        System.out.println("\n----------------------------------------------------------------------------------------");
        estudiantes.mostrarTabla();

        System.out.println("\n--- Busquedas ---");
        estudiantes.buscar("Emma");
        estudiantes.buscar("Jaime");
        estudiantes.buscar("Pimpon");
        
        System.out.println("\n----------------------------------------------------------------------------------------");
        System.out.println("\n--- Eliminar ---");
        estudiantes.eliminar("Jaime");
        estudiantes.eliminar("Pinocho");
        
        System.out.println("\n----------------------------------------------------------------------------------------");
        estudiantes.mostrarTabla();

        System.out.println("\n----------------------------------------------------------------------------------------");
        System.out.println("\n Muestra de colisiones\n");
        System.out.println("Agregando elementos que causan colisión...");
        estudiantes.insertar("Tobias", new Estudiante(24, "Física"));
        estudiantes.insertar("Sofia", new Estudiante(20, "Química"));
        estudiantes.mostrarTabla();
    }
}
