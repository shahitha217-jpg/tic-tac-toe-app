public class TicTacToe {

    // Method to convert slot → row & column
    public static int[] getPosition(int slot) {
        int index = slot - 1;   // convert to 0-based
        int row = index / 3;
        int col = index % 3;

        return new int[]{row, col};
    }

    public static void main(String[] args) {
        int slot = 5; // example input

        int[] pos = getPosition(slot);
        System.out.println("Row: " + pos[0]);
        System.out.println("Column: " + pos[1]);
    }
}