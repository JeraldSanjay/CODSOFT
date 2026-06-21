import java.util.Scanner;
import java.util.Random;

public class NumberGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int score = 0;
        String choice;

        do {
            int number = r.nextInt(100) + 1;
            int attempts = 10;
            boolean found = false;

            System.out.println("\n=== Number Guessing Game ===");
            System.out.println("I have chosen a number between 1 and 100.");
            System.out.println("You have 10 chances to guess it.");

            while (attempts > 0) {
                System.out.print("Enter your guess: ");
                int guess = sc.nextInt();

                if (guess == number) {
                    System.out.println("Congratulations! You guessed the correct number.");
                    score++;
                    found = true;
                    break;
                } else if (guess < number) {
                    System.out.println("Too low! Try again.");
                } else {
                    System.out.println("Too high! Try again.");
                }

                attempts--;
                System.out.println("Remaining attempts: " + attempts);
            }

            if (!found) {
                System.out.println("Sorry! You have used all your chances.");
                System.out.println("The correct number was: " + number);
            }

            System.out.println("Current Score: " + score);

            System.out.print("Do you want to play another round? (yes/no): ");
            choice = sc.next();
        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("Thanks for playing!");
        System.out.println("Your Final Score: " + score);

    }
}