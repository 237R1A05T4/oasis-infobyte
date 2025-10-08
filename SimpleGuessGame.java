import java.util.Scanner;
public class SimpleGuessGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int randomNumber = (int) (Math.random() * 100) + 1;
        int attempts = 0;
        int maxAttempts = 7;
        boolean guessed = false;
        System.out.println("=== Welcome to Guess the Number Game ===");
        System.out.println("I have selected a number between 1 and 100.");
        System.out.println("You have " + maxAttempts + " chances to guess it!\n");
        while (attempts < maxAttempts) {
            System.out.print("Enter your guess: ");
            int guess = sc.nextInt();
            attempts++;
            if (guess == randomNumber) {
                System.out.println("🎉 Congratulations! You guessed it right in " + attempts + " attempts!");
                guessed = true;
                break;
            } else if (guess < randomNumber) {
                System.out.println("Your guess is too LOW!");
            } else {
                System.out.println("Your guess is too HIGH!");
            }
            System.out.println("Attempts left: " + (maxAttempts - attempts));
            System.out.println();
        }
        if (!guessed) {
            System.out.println("😢 Sorry, you're out of attempts!");
            System.out.println("The correct number was: " + randomNumber);
        }
        System.out.println("\n=== Game Over ===");
        sc.close();
    }
}
