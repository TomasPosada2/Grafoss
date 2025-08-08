import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Leer la cantidad de nodos y caminos
        System.out.print("Ingrese el número de nodos: ");
        int n = scanner.nextInt();
        System.out.print("Ingrese el número de caminos: ");
        int m = scanner.nextInt();

        // Crear el grafo
        Grafo grafo = new Grafo(n);

        // Leer los caminos
        for (int i = 0; i < m; i++) {
            System.out.print("Ingrese los datos del camino (u v d c): ");
            int u = scanner.nextInt();
            int v = scanner.nextInt();
            int d = scanner.nextInt();
            int c = scanner.nextInt();
            grafo.agregarCamino(u, v, d, c);
        }

        // Llamar a Dijkstra y Bellman-Ford
        System.out.println("\n--- Algoritmo de Dijkstra ---");
        Dijkstra.calcularCaminoMasCorto(grafo, 0);

        System.out.println("\n--- Algoritmo de Bellman-Ford ---");
        BellmanFord.calcularCaminoMasVictimas(grafo, 0);

        scanner.close();
    }
}
