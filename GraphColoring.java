// Simple Java Program for Graph Coloring
// Using Backtracking

public class GraphColoring {

    // Number of vertices
    static int V = 4;

    // Number of colors
    static int m = 3;

    // Function to check safe color
    static boolean isSafe(int graph[][], int color[], int vertex, int c) {

        // Check adjacent vertices
        for (int i = 0; i < V; i++) {

            if (graph[vertex][i] == 1 && color[i] == c) {

                return false;
            }
        }

        return true;
    }

    // Backtracking Function
    static boolean solveColor(int graph[][], int m, int color[], int vertex) {

        // All vertices colored
        if (vertex == V)
            return true;

        // Try different colors
        for (int c = 1; c <= m; c++) {

            // Check safe color
            if (isSafe(graph, color, vertex, c)) {

                // Assign color
                color[vertex] = c;

                // Recursive call
                if (solveColor(graph, m, color, vertex + 1))
                    return true;

                // Backtrack
                color[vertex] = 0;
            }
        }

        return false;
    }

    // Main Method
    public static void main(String[] args) {

        // Graph matrix
        int graph[][] = {
                {0, 1, 1, 1},
                {1, 0, 1, 0},
                {1, 1, 0, 1},
                {1, 0, 1, 0}
        };

        // Color array
        int color[] = new int[V];

        // Solve graph coloring
        if (solveColor(graph, m, color, 0)) {

            System.out.println("Solution Found:");

            // Print colors
            for (int i = 0; i < V; i++) {

                System.out.println("Vertex " + i + " --> Color " + color[i]);
            }

        } else {

            System.out.println("No Solution");
        }
    }
}