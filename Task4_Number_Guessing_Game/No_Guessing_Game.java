package Task4_Number_Guessing_Game;

import java.util.Random;
import java.util.Scanner;

class No_Guessing_Game {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int secretNumber = random.nextInt(100) + 1; // 1 to 100
        int guess = 0;
        int attempts = 0;

        System.out.println("🎯 Welcome to Number Guessing Game!");
        System.out.println("Guess a number between 1 and 100");

        while (true) {
            try {
                System.out.print("Enter your guess: ");
                guess = sc.nextInt();
                attempts++;

                if (guess > secretNumber) {
                    System.out.println("Too High! Try again.");
                } else if (guess < secretNumber) {
                    System.out.println("Too Low! Try again.");
                } else {
                    System.out.println("🎉 Congratulations!");
                    System.out.println("You guessed the number in " 
                        + attempts + " attempts.");
                    break;
                }
            } catch (Exception e) {
                System.out.println("❌ Invalid input! Please enter a number.");
                sc.next(); // clear wrong input
            }
        }

        sc.close();
        System.out.println("Game Over. Thanks for playing!");
    }
}

