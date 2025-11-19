package com.example.steenpapierschaar;
import java.util.Random;
import java.util.Scanner;

public class SteenPapierSchaar {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Lijst met mogelijke keuzes
        String[] options = {"rock", "paper", "scissors"};

        // Scores voor speler en computer
        int playerScore = 0;
        int computerScore = 0;

        // Intro tekst
        System.out.println("Welcome to Rock-Paper-Scissors (Best of 5)!");
        System.out.println("First to reach 3 points wins the game.\n");

        // De game gaat door totdat iemand 3 punten heeft
        while (playerScore < 3 && computerScore < 3) {

            System.out.print("Choose: rock, paper or scissors:  ");
            String playerChoice = scanner.nextLine().toLowerCase();

            // Check voor geldige input
            if (!playerChoice.equals("rock") &&
                    !playerChoice.equals("paper") &&
                    !playerChoice.equals("scissors")) {

                System.out.println("Invalid choice, try again.\n");
                continue; //Spring terug naar het begin van de while-loop
            }

            // Computer maakt willekeurige keuze
            String computerChoice = options[random.nextInt(3)];
            System.out.println("Computer chooses: " + computerChoice);

            //Bepaal wie de ronde wint
            if (playerChoice.equals(computerChoice)) {
                System.out.println("It's a tie!");
            } else if (
                    (playerChoice.equals("rock") && computerChoice.equals("scissors")) ||
                            (playerChoice.equals("paper") && computerChoice.equals("rock")) ||
                            (playerChoice.equals("scissors") && computerChoice.equals("paper"))
            ) {
                //Speler wint ronde
                System.out.println("You win this round!");
                playerScore++;
            } else {
                //Computer wint ronde
                System.out.println("Computer wins this round!");
                computerScore++;
            }

            // Toon huidige score
            System.out.println("\nScore:");
            System.out.println("You: " + playerScore);
            System.out.println("Computer: " + computerScore);
            System.out.println("--------------------------\n");

        }

        //Bepaal eindwinnaar
        if (playerScore == 3) {
            System.out.println(" Congrats, you won the game!");
        } else {
            System.out.println("Thats too bad,  the computer won the game!");
        }

        System.out.println("Thanks for playing!");
    }
}
