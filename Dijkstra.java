// Simple Java Program for Dijkstra's Algorithm

public class Dijkstra {

    public static void main(String[] args) {

        int graph[][] = {
                {0, 4, 0, 0, 8},
                {4, 0, 8, 0, 11},
                {0, 8, 0, 7, 0},
                {0, 0, 7, 0, 9},
                {8, 11, 0, 9, 0}
        };

        int vertices = 5;

        // Distance array
        int distance[] = new int[vertices];

        // Visited array
        boolean visited[] = new boolean[vertices];

        // Initialize distance
        for (int i = 0; i < vertices; i++) {

            distance[i] = 999;
        }

        // Start vertex
        distance[0] = 0;

        // Dijkstra Algorithm
        for (int count = 0; count < vertices - 1; count++) {

            int min = 999;
            int u = 0;

            // Find minimum distance vertex
            for (int i = 0; i < vertices; i++) {

                if (!visited[i] && distance[i] < min) {

                    min = distance[i];
                    u = i;
                }
            }

            // Mark as visited
            visited[u] = true;

            // Update distances
            for (int v = 0; v < vertices; v++) {

                if (!visited[v]
                        && graph[u][v] != 0
                        && distance[u] + graph[u][v] < distance[v]) {

                    distance[v] = distance[u] + graph[u][v];
                }
            }
        }

        // Print shortest distances
        System.out.println("Shortest Distance from Vertex 0:");

        for (int i = 0; i < vertices; i++) {

            System.out.println("0 to " + i + " = " + distance[i]);
        }
    }
}