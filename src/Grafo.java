import java.util.*;

public class Grafo {
    private int n;
    private List<List<Arista>> adyacencia;
    private int[] victimas;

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
        adyacencia.get(u).add(new Arista(v, d, c));
        victimas[v] = Math.max(victimas[v], c);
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

