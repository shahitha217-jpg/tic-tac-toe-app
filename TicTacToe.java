import java.util.Scanner;

class Tic_Tac_ToeApp {

    // Method to get slot input from user
    public static int getSlotInput() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a slot number (1-9): ");

        int slot = sc.nextInt();  // Read integer input

        return slot;  // Return slot value to game logic
    }

    public static void main(String[] args) {

        int chosenSlot = getSlotInput();

        System.out.println("You selected slot: " + chosenSlot);
    }
}