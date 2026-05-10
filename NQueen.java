// Simple Java Program for N-Queen Problem
// Using Backtracking

public class NQueen {

    // Size of chessboard
    static int N = 4;

    // Function to print board
    static void printBoard(int board[][]) {

        for (int i = 0; i < N; i++) {

            for (int j = 0; j < N; j++) {

                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }
    }

    // Function to check safe position
    static boolean isSafe(int board[][], int row, int col) {

        int i, j;

        // Check left side
        for (i = 0; i < col; i++) {

            if (board[row][i] == 1)
                return false;
        }

        // Check upper diagonal
        for (i = row, j = col; i >= 0 && j >= 0; i--, j--) {

            if (board[i][j] == 1)
                return false;
        }

        // Check lower diagonal
        for (i = row, j = col; j >= 0 && i < N; i++, j--) {

            if (board[i][j] == 1)
                return false;
        }

        return true;
    }

    // Backtracking Function
    static boolean solveQueen(int board[][], int col) {

        // All queens placed
        if (col >= N)
            return true;

        // Try every row
        for (int i = 0; i < N; i++) {

            // Check safe position
            if (isSafe(board, i, col)) {

                // Place queen
                board[i][col] = 1;

                // Recursive call
                if (solveQueen(board, col + 1))
                    return true;

                // Backtrack
                board[i][col] = 0;
            }
        }

        return false;
    }

    // Main Method
    public static void main(String[] args) {

        int board[][] = {
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0},
                {0, 0, 0, 0}
        };

        // Solve N-Queen
        if (solveQueen(board, 0)) {

            System.out.println("Solution Found:");

            printBoard(board);

        } else {

            System.out.println("No Solution");
        }
    }
}