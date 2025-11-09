package BusquedaHash;

import java.util.LinkedList;

// clase que representa un empleado con sus datos básicos
class Empleado {
    private String id;
    private String nombre;
    private String puesto;
    private double salario;

    // constructor
    public Empleado(String id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
    }

    // getter para obtener el id del empleado
    public String getId() { return id; }

    // método para mostrar los datos del empleado como texto
    @Override
    public String toString() {
        return "[id: " + id + ", nombre: " + nombre + ", puesto: " + puesto + ", salario: $" + salario + "]";
    }
}

// clase genérica para guardar pares clave-valor
class Par<K, V> {
    K clave;
    V valor;
    public Par(K clave, V valor) {
        this.clave = clave;
        this.valor = valor;
    }
}

// clase que implementa la tabla hash con encadenamiento y rehashing
class TablaHashRehash {
    // arreglo de listas enlazadas para manejar colisiones
    private LinkedList<Par<String, Empleado>>[] tabla;
    // número de elementos actuales
    private int numElementos;
    // factor de carga máximo antes de hacer rehash
    private double factorCargaMax = 0.75;

    // constructor: crea la tabla con el tamaño inicial indicado
    @SuppressWarnings("unchecked")
    public TablaHashRehash(int tamanioInicial) {
        tabla = new LinkedList[tamanioInicial];
        // inicializa cada posición con una lista vacía
        for (int i = 0; i < tamanioInicial; i++) {
            tabla[i] = new LinkedList<>();
        }
        numElementos = 0;
    }

    // función hash: convierte la clave en un índice dentro de la tabla
    private int funcionHash(String clave) {
        int hash = 0;
        for (char c : clave.toCharArray()) {
            hash = (31 * hash + c) % tabla.length; // usa multiplicador 31 para mejorar distribución
        }
        return hash;
    }

    // calcula el factor de carga actual
    private double factorCarga() {
        return (double) numElementos / tabla.length;
    }

    // método para duplicar el tamaño de la tabla y reinsertar todos los elementos
    private void rehash() {
        System.out.println("\nrehashing: aumentando tamaño de tabla a " + (tabla.length * 2));
        LinkedList<Par<String, Empleado>>[] tablaVieja = tabla;

        // crea una nueva tabla con el doble de tamaño
        @SuppressWarnings("unchecked")
        LinkedList<Par<String, Empleado>>[] nueva = new LinkedList[tabla.length * 2];
        for (int i = 0; i < nueva.length; i++) nueva[i] = new LinkedList<>();
        tabla = nueva;
        numElementos = 0;

        // reinserta todos los elementos antiguos en la nueva tabla
        for (LinkedList<Par<String, Empleado>> lista : tablaVieja) {
            for (Par<String, Empleado> par : lista) {
                insertar(par.clave, par.valor);
            }
        }
    }

    // inserta un nuevo empleado o actualiza si ya existe
    public void insertar(String clave, Empleado empleado) {
        int indice = funcionHash(clave);

        // si ya existe, se actualiza el valor
        for (Par<String, Empleado> par : tabla[indice]) {
            if (par.clave.equals(clave)) {
                par.valor = empleado;
                System.out.println("empleado actualizado: " + clave);
                return;
            }
        }

        // si no existe, se agrega un nuevo par a la lista
        tabla[indice].add(new Par<>(clave, empleado));
        numElementos++;

        System.out.println("insertado: " + empleado + " en índice " + indice);

        // si el factor de carga es mayor al máximo permitido, se hace rehash
        if (factorCarga() > factorCargaMax) {
            rehash();
        }
    }

    // busca un empleado por su clave (id)
    public Empleado buscar(String clave) {
        int indice = funcionHash(clave);
        // recorre la lista del índice correspondiente
        for (Par<String, Empleado> par : tabla[indice]) {
            if (par.clave.equals(clave)) {
                System.out.println("encontrado: " + par.valor + " en índice " + indice);
                return par.valor;
            }
        }
        System.out.println("no se encontró el empleado con id " + clave);
        return null;
    }

    // elimina un empleado por su id
    public boolean eliminar(String clave) {
        int indice = funcionHash(clave);
        for (Par<String, Empleado> par : tabla[indice]) {
            if (par.clave.equals(clave)) {
                tabla[indice].remove(par);
                numElementos--;
                System.out.println("eliminado empleado con id " + clave);
                return true;
            }
        }
        System.out.println("no se pudo eliminar, el empleado con id " + clave + " no existe.");
        return false;
    }

    // muestra el contenido completo de la tabla hash
    public void mostrarTabla() {
        System.out.println("\ncontenido de la tabla hash:");
        for (int i = 0; i < tabla.length; i++) {
            System.out.print("índice " + i + ": ");
            if (tabla[i].isEmpty()) {
                System.out.println("(vacío)");
            } else {
                for (Par<String, Empleado> par : tabla[i]) {
                    System.out.print(par.valor + " -> ");
                }
                System.out.println("null");
            }
        }
        System.out.println("tamaño de tabla: " + tabla.length + " | elementos: " + numElementos);
    }
}

// clase principal con el método main
public class DirectorioHash {
    public static void main(String[] args) {
        // crea una tabla hash con tamaño inicial 5
        TablaHashRehash directorio = new TablaHashRehash(5);

        System.out.println("=== registro de empleados ===");
        // inserta varios empleados
        directorio.insertar("A001", new Empleado("A001", "carlos pérez", "gerente", 18000));
        directorio.insertar("B023", new Empleado("B023", "ana torres", "diseñadora", 12000));
        directorio.insertar("C105", new Empleado("C105", "luis gómez", "programador", 15000));
        directorio.insertar("D210", new Empleado("D210", "maría lópez", "contadora", 14000));
        directorio.insertar("E015", new Empleado("E015", "jorge ramírez", "soporte técnico", 11000));
        directorio.insertar("F032", new Empleado("F032", "lucía rivera", "analista", 16000));

        // muestra el contenido de la tabla
        directorio.mostrarTabla();

        System.out.println("\n=== búsquedas ===");
        // busca un empleado existente
        directorio.buscar("C105");
        // intenta buscar uno que no existe
        directorio.buscar("Z999");

        System.out.println("\n=== eliminaciones ===");
        // elimina un empleado existente
        directorio.eliminar("B023");
        // intenta eliminar uno que no existe
        directorio.eliminar("X001");

        // muestra la tabla final
        directorio.mostrarTabla();
    }
}