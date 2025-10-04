import java.util.Scanner;
public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String playerAMove = "";
        int playerANum = -1;
        String playerBMove = "";
        int playerBNum = -1;
        int result = -1;
        boolean playAgain = false;

        do {
            playAgain = false;
            do {
                System.out.print("Player A enter your move (R, P, S) or (r, p, s): ");
                playerAMove = in.nextLine();
                if (playerAMove.equals("R") || playerAMove.equals("r")) {
                    playerANum = 0;
                    playerAMove = "Rock";
                } else if (playerAMove.equals("P") || playerAMove.equals("p")) {
                    playerANum = 1;
                    playerAMove = "Paper";
                } else if (playerAMove.equals("S") || playerAMove.equals("s")) {
                    playerANum = 2;
                    playerAMove = "Scissors";
                } else {
                    System.out.println("Invalid input, try again.");
                }
            } while (playerANum == -1);

            do {
                System.out.print("Player B enter your move (R, P, S) or (r, p, s): ");
                playerBMove = in.nextLine();
                if (playerBMove.equals("R") || playerBMove.equals("r")) {
                    playerBNum = 0;
                    playerBMove = "Rock";
                } else if (playerBMove.equals("P") || playerBMove.equals("p")) {
                    playerBNum = 1;
                    playerBMove = "Paper";
                } else if (playerBMove.equals("S") || playerBMove.equals("s")) {
                    playerBNum = 2;
                    playerBMove = "Scissors";
                } else {
                    System.out.println("Invalid input, try again.");
                }
            } while (playerBNum == -1);

            result = (playerANum - playerBNum + 3) % 3;

            if (result == 0) {
                System.out.println(playerAMove + " Vs. " + playerBMove + ", it's a tie.");
            } else if (result == 1) {
                if (playerAMove.equals("Rock")) {
                    System.out.println("Rock breaks Scissors, Player A wins.");
                } else if (playerAMove.equals("Paper")) {
                    System.out.println("Paper covers Rock, Player A wins.");
                } else {
                    System.out.println("Scissors cuts Paper, Player A wins.");
                }
            } else {
                if (playerBMove.equals("Rock")) {
                    System.out.println("Rock breaks Scissors, Player B wins.");
                } else if (playerBMove.equals("Paper")) {
                    System.out.println("Paper covers Rock, Player B wins.");
                } else {
                    System.out.println("Scissors cuts Paper, Player B wins.");
                }
            }
            System.out.print("Enter y if you want to play again: ");
            if (in.nextLine().equals("y")) {
                playAgain = true;
            }
        } while (playAgain);
    }
}