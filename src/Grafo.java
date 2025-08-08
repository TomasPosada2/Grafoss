import java.util.*;

public class Grafo {
    private int n;  // Número de nodos
    private List<List<Arista>> adyacencia;  // Lista de adyacencia
    private int[] victimas;  // Almacena la cantidad de víctimas por nodo

    // Constructor del grafo
    public Grafo(int n) {
        this.n = n;
        adyacencia = new ArrayList<>();
        victimas = new int[n];
        for (int i = 0; i < n; i++) {
            adyacencia.add(new ArrayList<>());
        }
    }

    // Obtener el número de nodos
    public int obtenerCantidadNodos() {
        return n;
    }

    // Método para agregar un camino (arista) en el grafo
    public void agregarCamino(int u, int v, int d, int c) {
        adyacencia.get(u).add(new Arista(v, d, c));  // Camino de u a v
        victimas[v] = Math.max(victimas[v], c);  // Almacenar la cantidad máxima de víctimas en el nodo v
    }

    // Obtener lista de caminos
    public List<Arista> obtenerCaminos(int u) {
        return adyacencia.get(u);
    }

    // Obtener victimas de un nodo
    public int obtenerVictimas(int nodo) {
        return victimas[nodo];
    }
}

