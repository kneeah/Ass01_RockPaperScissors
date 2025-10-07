import java.util.Scanner;

public class Ass01_RockPaperScissors {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String playAgain;
        String moveA;
        String moveB;
        System.out.println("Welcome to Rock Paper Scissors!");
        do {
            // Player A Input
            boolean validA = false;
            do {
                System.out.print("Enter move for Player A (R/P/S): ");
                if (in.hasNext()) {
                    moveA = in.next();
                    if (moveA.equalsIgnoreCase("R") || moveA.equalsIgnoreCase("P") || moveA.equalsIgnoreCase("S")) {
                        validA = true;
                    } else {
                        System.out.println("You said: " + moveA);
                        System.out.println("You must enter R, P, or S!");
                    }
                } else {
                    in.next(); // clear buffer
                    System.out.println("Invalid input. Try again!");
                }
            } while (!validA);
            // store last valid Player A move
            moveA = in.nextLine().trim(); // consume leftover newline (optional safety)
            // Player B Input
            boolean validB = false;
            do {
                System.out.print("Enter move for Player B (R/P/S): ");
                if (in.hasNext()) {
                    moveB = in.next();
                    if (moveB.equalsIgnoreCase("R") || moveB.equalsIgnoreCase("P") || moveB.equalsIgnoreCase("S")) {
                        validB = true;
                        // evaluate game result
                        System.out.println();
                        System.out.println("Player A: " + moveA.toUpperCase() + " vs Player B: " + moveB.toUpperCase());
                        if (moveA.equalsIgnoreCase("R")) {
                            if (moveB.equalsIgnoreCase("R")) {
                                System.out.println("Rock vs Rock — It's a Tie!");
                            } else if (moveB.equalsIgnoreCase("P")) {
                                System.out.println("Paper covers Rock — Player B wins!");
                            } else {
                                System.out.println("Rock breaks Scissors — Player A wins!");
                            }
                        } else if (moveA.equalsIgnoreCase("P")) {
                            if (moveB.equalsIgnoreCase("R")) {
                                System.out.println("Paper covers Rock — Player A wins!");
                            } else if (moveB.equalsIgnoreCase("P")) {
                                System.out.println("Paper vs Paper — It's a Tie!");
                            } else {
                                System.out.println("Scissors cuts Paper — Player B wins!");
                            }
                        } else if (moveA.equalsIgnoreCase("S")) {
                            if (moveB.equalsIgnoreCase("R")) {
                                System.out.println("Rock breaks Scissors — Player B wins!");
                            } else if (moveB.equalsIgnoreCase("P")) {
                                System.out.println("Scissors cuts Paper — Player A wins!");
                            } else {
                                System.out.println("Scissors vs Scissors — It's a Tie!");
                            }
                        }
                    } else {
                        System.out.println("You said: " + moveB);
                        System.out.println("You must enter R, P, or S!");
                    }
                } else {
                    in.next();
                    System.out.println("Invalid input. Try again!");
                }
            } while (!validB);
            // Play Again?
            System.out.print("\nPlay again? (Y/N): ");
            playAgain = in.next();
            System.out.println();
        } while (playAgain.equalsIgnoreCase("Y"));
        System.out.println("Thanks for playing! Goodbye!");
    }
}