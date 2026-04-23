import java.util.Random;

class Tic_Tac_ToeApp {

    // Game state variables
    static String currentPlayer;
    static char player1Symbol;
    static char player2Symbol;

    public static void main(String[] args) {

        Random random = new Random();

        System.out.println("Game Started...");

        // Random toss (0 or 1)
        int toss = random.nextInt(2);

        // Conditional logic to assign starting player and symbols
        if (toss == 0) {
            currentPlayer = "Player 1";
            player1Symbol = 'X';
            player2Symbol = 'O';
        } else {
            currentPlayer = "Player 2";
            player2Symbol = 'X';
            player1Symbol = 'O';
        }

        // Display results
        System.out.println("Toss Result: " + toss);
        System.out.println(currentPlayer + " will start first!");
        System.out.println("Player 1 Symbol: " + player1Symbol);
        System.out.println("Player 2 Symbol: " + player2Symbol);

        // Stored state for further gameplay
        System.out.println("Current Player: " + currentPlayer);
    }
}