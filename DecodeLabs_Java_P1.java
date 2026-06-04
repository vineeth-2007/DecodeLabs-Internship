import java.util.*;

public class DecodeLabs_Java_P1 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        char playAgain;
        int score = 0;

        do {

            int targetNumber = random.nextInt(100) + 1;
            int guess = 0;
            int attempts = 0;
            int maxAttempts = 7;

            System.out.println("\n===== NUMBER GUESSING GAME =====");
            System.out.println("Guess the number between 1 and 100");
            System.out.println("You have " + maxAttempts + " attempts.");

            while (guess != targetNumber && attempts < maxAttempts) {

                System.out.print("Enter your guess: ");

                try {
                    guess = sc.nextInt();
                    attempts++;

                    if (guess > targetNumber) {
                        System.out.println("Too High!");
                    } 
                    else if (guess < targetNumber) {
                        System.out.println("Too Low!");
                    } 
                    else {
                        System.out.println("Correct! You guessed the number.");
                        score++;
                    }

                    System.out.println("Attempts Left: " + (maxAttempts - attempts));

                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Please enter numbers only.");
                    sc.nextLine(); // clear buffer
                }
            }

            if (guess != targetNumber) {
                System.out.println("Game Over!");
                System.out.println("The correct number was: " + targetNumber);
            }

            System.out.println("Current Score: " + score);

            System.out.print("Do you want to play again? (Y/N): ");
            playAgain = sc.next().charAt(0);

        } while (playAgain == 'Y' || playAgain == 'y');

        System.out.println("Thank you for playing!");
        sc.close();
    }
}