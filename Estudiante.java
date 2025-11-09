/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BusquedaHash;

/**
 *
 * @author Gabo0
 */
public class Estudiante {
    private int edad,semestre;
    private String carrera;
    
    public Estudiante(int edad, String carrera) {
        this.edad = edad;
        this.carrera = carrera;
        this.semestre = 0;
    }
    
    public Estudiante(int edad, String carrera, int semestre) {
        this.edad = edad;
        this.carrera = carrera;
        this.semestre = semestre;
    }
    
    @Override
    public String toString() {
        if (semestre > 0) {
            return " edad: " + edad + ", carrera: " + carrera + ", semestre: " + semestre + " ";
        }
        return " edad: " + edad + ", carrera: " + carrera + " ";
    }
}

class ParClaveValor {
    String clave;
    Estudiante valor;
    
    public ParClaveValor(String clave, Estudiante valor) {
        this.clave = clave;
        this.valor = valor;
    }
}

class TablaHash1 
{
    private ParClaveValor[][] tabla;
    // Contsdor para elementos por índice
    private int[] contadores;          
    private int tamanio;
    // Este atributo da el maximo de elementos por indice(para el manejo de colisiones)
    private int capacidadPorIndice;   
    private int numElementos;
    
    public TablaHash1(int tamanio, int capacidadPorIndice) 
    {
        this.tamanio = tamanio;
        this.capacidadPorIndice = capacidadPorIndice;
        this.tabla = new ParClaveValor[tamanio][capacidadPorIndice];
        this.contadores = new int[tamanio];
        this.numElementos = 0;
        
        //Recorre los indices y pone sus contadores en 0, ya que aún no hay elementos.
        for (int i = 0; i < tamanio; i++) {
            contadores[i] = 0;
        }
    }
    
    //Recorre cada letra del nombre y suma su valor ASCII
    //Este metodo nos devolverá un valor entre 0 y el limite del arreglo
    //Y ese valor que de como reultado, mas adelante se convertirá en el indice
    int funcionHash(String clave) {
        int suma = 0;
        for (int i = 0; i < clave.length(); i++) {
            suma += clave.charAt(i);
        }
        return suma % tamanio;
    }
    
    void insertar(String clave, Estudiante valor) {
        int indice = funcionHash(clave);
        
        //Verifica si la clave coincide y actualiza el valor
        for (int i = 0; i < contadores[indice]; i++) {
            if (tabla[indice][i].clave.equals(clave)) {
                tabla[indice][i].valor = valor;
                System.out.println("Valor Actualizado: '" + clave + "' -> " + valor + " en índice " + indice);
                return;
            }
        }
        
        // Verificar si hay espacio disponible
        if (contadores[indice] >= capacidadPorIndice) {
            System.out.println("Ya no hay espacio en índice " + indice + " para insertar '" + clave + "'");
            return;
        }
        
        // Si hay espacio y no existe, agrega la primera posición libre
        tabla[indice] [contadores[indice]] = new ParClaveValor(clave, valor);
        contadores[indice]++;
        numElementos++;
        System.out.println("Estudiante insertado: '" + clave + "' -> " + valor + " en indice " + indice);
    }
    
    // Buscar un valor por su clave
    public Estudiante buscar(String clave) {
        int indice = funcionHash(clave);
        System.out.println("\n Buscar: '" + clave + "'");
        System.out.println(" Indice calculado: " + indice);
        
        // Buscar en el arreglo del índice (manejo de colisiones)
        for (int i = 0; i < contadores[indice]; i++) 
        {
            if (tabla[indice][i].clave.equals(clave)) 
            {
                System.out.println("Valor encontrado: " + tabla[indice][i].valor);
                return tabla[indice][i].valor;
            }
        }
        
        System.out.println("No se encontró el estudiante");
        return null;
    }
    
    // Eliminar  elemento por clave
    boolean eliminar(String clave) {
        int indice = funcionHash(clave);
        
        // Buscar el elemento a eliminar
        for (int i = 0; i < contadores[indice]; i++) {
            if (tabla[indice][i].clave.equals(clave)) {
                // Desplazar elementos hacia la izquierda reorganizando el arreglo
                for (int j = i; j < contadores[indice] - 1; j++) {
                    tabla[indice][j] = tabla[indice][j + 1];
                }
                
                // Pone en nulo el ultimo valor ya que estaría vacio por la eliminación
                //Se le resta uno al contador y al numero de elementos ya que ahora hay un valor menos
                tabla[indice][contadores[indice] - 1] = null;
                contadores[indice]--;
                numElementos--;
                System.out.println(clave +" se eliminó de la lista");
                //Retornará true si la eliminación se cumplió
                return true;
            }
        }
        //La unica manera que no podría eliminar al elemento es si no existe dicho elemento
        //Por lo tanto retornará false en caso de no cumplirse la eliminación
        System.out.println("No se pudo eliminar a '" + clave + "' (ya que no existe)");
        return false;
    }
    
    // Mostrar el contenido completo de la tabla hash
    public void mostrarTabla() {
        
        System.out.println("\n Tabla de Estudiantes \n");
        
        for (int i = 0; i < tamanio; i++) {
            if (contadores[i] > 0) {
                System.out.print("Indice " + i + ": [");
                for (int j = 0; j < contadores[i]; j++) {
                    System.out.print("('" + tabla[i][j].clave + "', " + tabla[i][j].valor + ")");
                    if (j < contadores[i] - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.println("]");
            } else {
                System.out.println("Indice " + i + ": (vacío)");
            }
        }
        
        System.out.println("\nTotal de elementos: " + numElementos);
        System.out.println("Capacidad por índice: " + capacidadPorIndice + "\n");
    }
}

