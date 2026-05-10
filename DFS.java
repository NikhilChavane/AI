// Simple Java Program for DFS Traversal

public class DFS {

    // Recursive DFS Function
    static void dfs(int graph[][], boolean visited[], int node) {

        // Mark node as visited
        visited[node] = true;

        // Print node
        System.out.print(node + " ");

        // Visit connected nodes
        for (int i = 0; i < graph.length; i++) {

            // Check connection and not visited
            if (graph[node][i] == 1 && !visited[i]) {

                // Recursive call
                dfs(graph, visited, i);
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

        // Array to track visited nodes
        boolean visited[] = new boolean[5];

        System.out.println("DFS Traversal:");

        // Start DFS from node 0
        dfs(graph, visited, 0);
    }
}