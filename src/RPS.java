/*
2.	Code the Rock Paper Scissors program:
a.	Get a move choice from playerA which must be R, P, S or r, p, s
Loop until you get a valid move
b.	Get a move choice from playerB in the same manner
c.	Display the results using the accepted phrases from the game
Rock breaks Scissors,
Paper covers Rock,
Scissors cuts Paper
and indicate the winner (Player A wins) or
Rock vs Rock it’s a Tie!  Etc…
d.	Prompt the user to play again [Y/N]
e.	Continue or terminate based on the user’s choice.

 */
import java.util.Scanner;

public class RPS {
    public static void main(String[] args) {
        String PlayerA;
        String PlayerB;
        String Choice;
        boolean ChosenChoice = false;

        boolean playAgain = true;

        do {
            Scanner input = new Scanner(System.in);
            ChosenChoice = false;

            System.out.println("Player A, enter your move (R, P, S): ");
            PlayerA = input.nextLine();
            while (!PlayerA.equalsIgnoreCase("R") && !PlayerA.equalsIgnoreCase("P") && !PlayerA.equalsIgnoreCase("S")) {
                System.out.println("Invalid move. Please enter R, P, or S: ");
                PlayerA = input.nextLine();
            }


            System.out.println("Player B, enter your move (R, P, S): ");
            PlayerB = input.nextLine();
            while (!PlayerB.equalsIgnoreCase("R") && !PlayerB.equalsIgnoreCase("P") && !PlayerB.equalsIgnoreCase("S")) {
                System.out.println("Invalid move. Please enter R, P, or S: ");
                PlayerB = input.nextLine();
            }

            PlayerA = PlayerA.toUpperCase();
            PlayerA = PlayerA.toUpperCase();
            PlayerB = PlayerB.toUpperCase();

            switch (PlayerA) {
                case "R":
                    if (PlayerB.equals("R")) {
                        System.out.println("It's a tie! Rock vs Rock");
                    } else if (PlayerB.equals("S")) {
                        System.out.println("Player A wins! Rock breaks Scissors");
                    } else {
                        System.out.println("Player B wins! Paper covers Rock");
                    }
                    break;

                case "S":
                    if (PlayerB.equals("S")) {
                        System.out.println("It's a tie! Scissors vs Scissors");
                    } else if (PlayerB.equals("P")) {
                        System.out.println("Player A wins! Scissors cuts Paper");
                    } else {
                        System.out.println("Player B wins! Rock breaks Scissors");
                    }
                    break;

                case "P":
                    if (PlayerB.equals("P")) {
                        System.out.println("It's a tie! Paper vs Paper");
                    } else if (PlayerB.equals("R")) {
                        System.out.println("Player A wins! Paper covers Rock");
                    } else {
                        System.out.println("Player B wins! Scissors cuts Paper");
                    }
                    break;
            }



            System.out.println("Do you want to play again? (Y/N) ");
            Choice = input.nextLine();

            while (!ChosenChoice) {
                if (Choice.equalsIgnoreCase("N")) {
                    playAgain = false;
                    System.out.println("Thanks for playing!");
                    ChosenChoice = true;
                    break;

                } else if (Choice.equalsIgnoreCase("Y")) {
                    playAgain = true;
                    System.out.println("Playing again...");
                    ChosenChoice = true;
                    continue;

                } else {
                    System.out.println("Invalid choice. Please enter Y or N");
                    ChosenChoice = false;
                    Choice = input.nextLine();
                }


                }




        } while(playAgain);
    }
}



