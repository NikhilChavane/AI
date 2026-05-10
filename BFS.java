// Simple Java Program for BFS Traversal

import java.util.*;

public class BFS {

    // BFS Function
    public static void bfs(int graph[][], int start) {

        // Array to check visited nodes
        boolean visited[] = new boolean[graph.length];

        // Queue for BFS
        Queue<Integer> q = new LinkedList<>();

        // Mark start node as visited
        visited[start] = true;

        // Add start node to queue
        q.add(start);

        System.out.println("BFS Traversal:");

        while (!q.isEmpty()) {

            // Remove node from queue
            int node = q.poll();

            // Print node
            System.out.print(node + " ");

            // Visit connected nodes
            for (int i = 0; i < graph.length; i++) {

                // Check connection and not visited
                if (graph[node][i] == 1 && !visited[i]) {

                    visited[i] = true;

                    q.add(i);
                }
            }
        }
    }

    // Main Method
    public static void main(String[] args) {

        // Undirected Graph using adjacency matrix
        int graph[][] = {
                {0, 1, 1, 0, 0},
                {1, 0, 0, 1, 0},
                {1, 0, 0, 0, 1},
                {0, 1, 0, 0, 0},
                {0, 0, 1, 0, 0}
        };

        // Start BFS from node 0
        bfs(graph, 0);
    }
}