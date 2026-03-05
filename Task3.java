import java.util.Random;
import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        int rounds = 0;
        boolean playAgain = true;

        System.out.println("===== GUESS THE NUMBER GAME =====");

        while (playAgain) {

            rounds++;
            int number = random.nextInt(100) + 1;  // Random number 1–100
            int attempts = 0;
            int maxAttempts = 5;
            boolean isGuessed = false;

            System.out.println("\nRound " + rounds);
            System.out.println("Guess a number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (attempts < maxAttempts) {

                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();
                attempts++;

                if (guess == number) {
                    System.out.println("Correct! 🎉");
                    int score = (maxAttempts - attempts + 1) * 10;
                    totalScore += score;
                    System.out.println("You earned " + score + " points.");
                    isGuessed = true;
                    break;
                } 
                else if (guess < number) {
                    System.out.println("Too Low!");
                } 
                else {
                    System.out.println("Too High!");
                }

                System.out.println("Attempts left: " + (maxAttempts - attempts));
            }

            if (!isGuessed) {
                System.out.println("You lost! The correct number was: " + number);
            }

            System.out.println("Total Score: " + totalScore);

            System.out.print("\nPlay again? (yes/no): ");
            String choice = sc.next();

            if (!choice.equalsIgnoreCase("yes")) {
                playAgain = false;
            }
        }

        System.out.println("\nGame Over!");
        System.out.println("Rounds Played: " + rounds);
        System.out.println("Final Score: " + totalScore);

        sc.close();
    }
}
