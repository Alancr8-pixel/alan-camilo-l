import java.util.ArrayList;
import java.util.Scanner;

public class alan
 {

    // Clase para representar una conexión
    static class Arista {
        String destino;
        int peso;

        Arista(String destino, int peso) {
            this.destino = destino;
            this.peso = peso;
        }
    }

    // Clase para representar un vértice
    static class Vertice {
        String nombre;
        ArrayList<Arista> conexiones;

        Vertice(String nombre) {
            this.nombre = nombre;
            this.conexiones = new ArrayList<>();
        }
    }

    static ArrayList<Vertice> grafo = new ArrayList<>();

    // Agregar un vértice
    public static void agregarVertice(String nombre) {
        grafo.add(new Vertice(nombre));
    }

    // Buscar un vértice
    public static Vertice buscarVertice(String nombre) {
        for (Vertice v : grafo) {
            if (v.nombre.equals(nombre)) {
                return v;
            }
        }
        return null;
    }

    // Agregar una conexión con peso
    public static void agregarArista(String origen, String destino, int peso) {

        Vertice vOrigen = buscarVertice(origen);
        Vertice vDestino = buscarVertice(destino);

        if (vOrigen != null && vDestino != null) {
            vOrigen.conexiones.add(new Arista(destino, peso));
            vDestino.conexiones.add(new Arista(origen, peso));

            System.out.println("Conexion agregada: "
                    + origen + " <-> " + destino
                    + " | Peso: " + peso);
        } else {
            System.out.println("Uno de los vertices no existe.");
        }
    }

    // Imprimir el grafo
    public static void imprimirGrafo() {

        System.out.println("\n===== GRAFO PONDERADO =====");

        for (Vertice v : grafo) {
            System.out.print(v.nombre + " -> ");

            for (Arista a : v.conexiones) {
                System.out.print(a.destino + "(" + a.peso + ") ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        // Crear 6 vertices
        agregarVertice("A");
        agregarVertice("B");
        agregarVertice("C");
        agregarVertice("D");
        agregarVertice("E");
        agregarVertice("F");

        // Agregar conexiones con sus respectivos pesos
        agregarArista("A", "B", 5);
        agregarArista("A", "C", 3);
        agregarArista("B", "D", 2);
        agregarArista("C", "D", 4);
        agregarArista("C", "E", 6);
        agregarArista("D", "F", 1);
        agregarArista("E", "F", 7);

        // Mostrar el grafo
        imprimirGrafo();

        entrada.close();
    }
}