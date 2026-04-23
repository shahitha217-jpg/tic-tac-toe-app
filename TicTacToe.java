import java.util.Scanner;

public class TicTacToe {

    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    static Scanner sc = new Scanner(System.in);

    // Print board
    public static void printBoard() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Get input (UC3)
    public static int getSlot() {
        int slot;
        while (true) {
            System.out.print("Enter slot (1-9): ");
            slot = sc.nextInt();
            if (slot >= 1 && slot <= 9) break;
            System.out.println("Invalid input!");
        }
        return slot;
    }

    // Convert slot (UC4)
    public static int[] getPosition(int slot) {
        int index = slot - 1;
        return new int[]{index / 3, index % 3};
    }

    // Validate (UC5)
    public static boolean isValidMove(int r, int c) {
        return board[r][c] == '-';
    }

    // Update (UC6)
    public static void updateBoard(int r, int c, char sym) {
        board[r][c] = sym;
    }

    // Check win (basic)
    public static boolean checkWin(char s) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] == s && board[i][1] == s && board[i][2] == s) return true;
            if (board[0][i] == s && board[1][i] == s && board[2][i] == s) return true;
        }
        if (board[0][0] == s && board[1][1] == s && board[2][2] == s) return true;
        if (board[0][2] == s && board[1][1] == s && board[2][0] == s) return true;
        return false;
    }

    // Check draw
    public static boolean isDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == '-') return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {

        char currentPlayer = 'X';
        boolean gameOver = false;

        System.out.println("Game Start!");
        printBoard();

        while (!gameOver) {

            System.out.println("\nPlayer " + currentPlayer + " turn");

            int slot = getSlot();
            int[] pos = getPosition(slot);

            if (!isValidMove(pos[0], pos[1])) {
                System.out.println("Cell occupied! Try again.");
                continue;
            }

            updateBoard(pos[0], pos[1], currentPlayer);
            printBoard();

            // Check win
            if (checkWin(currentPlayer)) {
                System.out.println("Player " + currentPlayer + " wins!");
                gameOver = true;
            }
            // Check draw
            else if (isDraw()) {
                System.out.println("Game is a draw!");
                gameOver = true;
            }
            // Switch turn
            else {
                currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
            }
        }
    }
}