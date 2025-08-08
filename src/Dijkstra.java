import java.util.*;

public class Dijkstra {
    public static void calcularCaminoMasCorto(Grafo grafo, int origen) {
        int n = grafo.obtenerCantidadNodos();  // Usamos el número de nodos del grafo
        int[] distancias = new int[n];
        Arrays.fill(distancias, Integer.MAX_VALUE);  // Inicializamos las distancias a infinito
        distancias[origen] = 0;  // La distancia al nodo origen es 0

        // Cola de prioridad para explorar los nodos con la menor distancia primero
        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{origen, 0});  // Añadimos el nodo origen a la cola

        while (!pq.isEmpty()) {
            int[] actual = pq.poll();  // Extraemos el nodo con la menor distancia
            int nodo = actual[0];
            int distancia = actual[1];

            if (distancia > distancias[nodo]) continue;  // Si encontramos una distancia mayor, la ignoramos

            // Recorremos los caminos (aristas) desde el nodo actual
            for (Arista arista : grafo.obtenerCaminos(nodo)) {
                int nuevaDistancia = distancia + arista.distancia;
                if (nuevaDistancia < distancias[arista.destino]) {
                    distancias[arista.destino] = nuevaDistancia;  // Actualizamos la distancia
                    pq.add(new int[]{arista.destino, nuevaDistancia});  // Añadimos el nodo a la cola
                }
            }
        }

        // Imprimimos las distancias más cortas desde el nodo origen
        System.out.println("Camino más corto desde " + origen + ":");
        for (int i = 0; i < n; i++) {
            System.out.println("Nodo " + i + ": " + distancias[i]);
        }
    }
}

