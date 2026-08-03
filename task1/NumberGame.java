import java.util.Random;
import java.util.Scanner;

public class NumberGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int score = 0;
        char playAgain;

        do {

            int number = random.nextInt(100) + 1;
            int attempts = 5;
            boolean guessed = false;

            System.out.println("\nGuess a number between 1 and 100");

            while (attempts > 0) {

                System.out.print("Enter your guess: ");

                int guess;
                try {
                    guess = sc.nextInt();
                } catch (java.util.InputMismatchException e) {
                    System.out.println("Invalid Input. Please enter a number.");
                    sc.nextLine();
                    continue;
                }

                if (guess < 1 || guess > 100) {
                    System.out.println("Invalid Guess. Enter a number between 1 and 100.");
                    continue;
                }

                if (guess == number) {
                    System.out.println("Correct Guess!");
                    score++;
                    guessed = true;
                    break;
                } else if (guess > number) {
                    System.out.println("Too High!");
                } else {
                    System.out.println("Too Low!");
                }

                attempts--;
                System.out.println("Attempts Left: " + attempts);
            }

            if (!guessed) {
                System.out.println("Game Over! Number was " + number);
            }

            System.out.println("Current Score: " + score);

            System.out.print("Play Again? (Y/N): ");
            String input = sc.next();
            playAgain = (input.length() > 0) ? input.charAt(0) : 'N';

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("Final Score: " + score);
        sc.close();
    }
}
