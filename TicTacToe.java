public class TicTacToe {
    public static void main(String[] args) {
        // 1. Create a 3x3 2D array
        char[][] board = new char[3][3];

        // 2. Initialization Logic: Fill with '-'
        for (int i = 0; i < 3; i++) {       // Outer loop (rows)
            for (int j = 0; j < 3; j++) {   // Inner loop (columns)
                board[i][j] = '-';
            }
        }

        // 3. Print the Board
        System.out.println("Current Game Board:");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " "); // Print cell + space
            }
            System.out.println(); // Move to the next line after each row
        }
    }
}