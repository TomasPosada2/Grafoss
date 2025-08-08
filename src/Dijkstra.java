import java.util.*;

public class Dijkstra {
    public static void calcularCaminoMasCorto(Grafo grafo, int origen) {
        int n = grafo.obtenerCantidadNodos();
        int[] distancias = new int[n];
        Arrays.fill(distancias, Integer.MAX_VALUE);
        distancias[origen] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{origen, 0});

        while (!pq.isEmpty()) {
            int[] actual = pq.poll();
            int nodo = actual[0];
            int distancia = actual[1];

            if (distancia > distancias[nodo]) continue;

            for (Arista arista : grafo.obtenerCaminos(nodo)) {
                int nuevaDistancia = distancia + arista.distancia;
                if (nuevaDistancia < distancias[arista.destino]) {
                    distancias[arista.destino] = nuevaDistancia;
                    pq.add(new int[]{arista.destino, nuevaDistancia});
                }
            }
        }


        System.out.println("Camino más corto desde " + origen + ":");
        for (int i = 0; i < n; i++) {
            System.out.println("Nodo " + i + ": " + distancias[i]);
        }
    }
}

