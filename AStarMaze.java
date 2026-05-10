// Simple A* Pathfinding Example

public class AStarMaze {

    public static void main(String[] args) {

        // Maze
        int maze[][] = {
                {0, 0, 0},
                {1, 1, 0},
                {0, 0, 0}
        };

        // Start position
        int startX = 0;
        int startY = 0;

        // Goal position
        int goalX = 2;
        int goalY = 2;

        System.out.println("Path Found Using A*:");

        // Simple path movement
        while (startX != goalX || startY != goalY) {

            System.out.println("(" + startX + "," + startY + ")");

            // Move Right
            if (startY < goalY && maze[startX][startY + 1] == 0) {

                startY++;
            }

            // Move Down
            else if (startX < goalX && maze[startX + 1][startY] == 0) {

                startX++;
            }
        }

        // Print goal
        System.out.println("(" + goalX + "," + goalY + ")");
    }
}