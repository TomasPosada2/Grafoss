import java.util.*;

public class BellmanFord {
    public static void calcularCaminoMasVictimas(Grafo grafo, int origen) {
        int n = grafo.obtenerCantidadNodos();  // Usamos el número de nodos del grafo
        int[] victimasTotales = new int[n];
        Arrays.fill(victimasTotales, 0);  // Inicializamos las víctimas a 0
        victimasTotales[origen] = grafo.obtenerVictimas(origen);  // Establecemos las víctimas en el nodo origen

        // Bellman-Ford modificado para maximizar las víctimas
        for (int i = 1; i < n - 1; i++) {
            for (int u = 0; u < n; u++) {
                for (Arista arista : grafo.obtenerCaminos(u)) {
                    int nuevoTotalVictimas = victimasTotales[u] + arista.victimas;
                    if (nuevoTotalVictimas > victimasTotales[arista.destino]) {
                        victimasTotales[arista.destino] = nuevoTotalVictimas;
                    }
                }
            }
        }

        // Imprimimos las víctimas totales desde el nodo origen
        System.out.println("Camino con más víctimas desde " + origen + ":");
        for (int i = 0; i < n; i++) {
            System.out.println("Nodo " + i + ": " + victimasTotales[i]);
        }
    }
}
