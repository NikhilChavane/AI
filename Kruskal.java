// Simple Java Program for Kruskal's Algorithm

public class Kruskal {

    // Find parent
    static int find(int parent[], int i) {

        while (parent[i] != i) {
            i = parent[i];
        }

        return i;
    }

    // Union of two sets
    static void union(int parent[], int x, int y) {

        int a = find(parent, x);
        int b = find(parent, y);

        parent[a] = b;
    }

    public static void main(String[] args) {

        // Edges: source, destination, cost
        int edges[][] = {
                {0, 1, 2},
                {1, 2, 3},
                {1, 4, 5},
                {0, 3, 6},
                {2, 4, 7}
        };

        int vertices = 5;

        // Parent array
        int parent[] = new int[vertices];

        // Initialize parent
        for (int i = 0; i < vertices; i++) {
            parent[i] = i;
        }

        int totalCost = 0;

        System.out.println("Edges in Minimum Spanning Tree:");

        // Process edges
        for (int i = 0; i < edges.length; i++) {

            int u = edges[i][0];
            int v = edges[i][1];
            int cost = edges[i][2];

            // Check cycle
            if (find(parent, u) != find(parent, v)) {

                System.out.println(u + " - " + v + " = " + cost);

                totalCost = totalCost + cost;

                union(parent, u, v);
            }
        }

        // Print total cost
        System.out.println("Total Cost = " + totalCost);
    }
}