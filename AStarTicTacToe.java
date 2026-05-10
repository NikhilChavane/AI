// Simple A* Algorithm for Tic-Tac-Toe

public class AStarTicTacToe {

    // Function to find best move using simple heuristic
    static void findBestMove(char board[][]) {

        int bestScore = -1;
        int row = -1;
        int col = -1;

        // Check all positions
        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                // Check empty space
                if (board[i][j] == '_') {

                    // Temporary move
                    board[i][j] = 'X';

                    // Heuristic score
                    int score = heuristic(board);

                    // Undo move
                    board[i][j] = '_';

                    // Find best score
                    if (score > bestScore) {

                        bestScore = score;
                        row = i;
                        col = j;
                    }
                }
            }
        }

        // Place best move
        board[row][col] = 'X';

        System.out.println("Best Move using A*:");

        printBoard(board);
    }

    // Heuristic Function
    static int heuristic(char board[][]) {

        int score = 0;

        // Count number of X
        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[i][j] == 'X') {
                    score++;
                }
            }
        }

        return score;
    }

    // Function to print board
    static void printBoard(char board[][]) {

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }
    }

    // Main Method
    public static void main(String[] args) {

        // Tic-Tac-Toe board
        char board[][] = {
                {'X', 'O', 'X'},
                {'O', '_', '_'},
                {'_', '_', '_'}
        };

        // Find best move
        findBestMove(board);
    }
}