// Simple Java Program for Prim's Algorithm

public class Prims {

    public static void main(String[] args) {

        // Graph matrix
        int graph[][] = {
                {0, 2, 0, 6, 0},
                {2, 0, 3, 8, 5},
                {0, 3, 0, 0, 7},
                {6, 8, 0, 0, 9},
                {0, 5, 7, 9, 0}
        };

        int vertices = 5;

        // Selected vertices
        boolean selected[] = new boolean[vertices];

        // Start from vertex 0
        selected[0] = true;

        System.out.println("Edges in Minimum Spanning Tree:");

        // Number of edges
        int edge = 0;

        while (edge < vertices - 1) {

            int min = 999;
            int x = 0;
            int y = 0;

            // Find minimum edge
            for (int i = 0; i < vertices; i++) {

                if (selected[i]) {

                    for (int j = 0; j < vertices; j++) {

                        if (!selected[j] && graph[i][j] != 0) {

                            if (graph[i][j] < min) {

                                min = graph[i][j];
                                x = i;
                                y = j;
                            }
                        }
                    }
                }
            }

            // Print selected edge
            System.out.println(x + " - " + y + " = " + graph[x][y]);

            // Mark vertex as selected
            selected[y] = true;

            edge++;
        }
    }
}