import java.util.Scanner;
import java.util.Random;

public class Task1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random randomnum = new Random();

        int score = 0;               
        boolean continueplay= true;

        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("      NUMBER GUESSING CHALLENGE   ");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        while (continueplay) {
            int secret = randomnum.nextInt(100) + 1; 
            int chance = 5;
            boolean guess = false;

            System.out.println("\nNumber should be choosen in between 1 and 100.");
            System.out.println("You have " + chance + " attempts to find the correct one");

            while (chance > 0) {
                System.out.print("Enter your guess: ");
                int user;
                if (!input.hasNextInt()) {
                    System.out.println("Invalid Input. Please enter a number.");
                    input.next(); 
                    continue;
                }
                user = input.nextInt();
                chance--;
                if (user == secret) {
                    System.out.println(" Excellent !!! You found the number!");
                    score++;
                    guess = true;
                    break;
                } else if (user < secret) {
                    System.out.println("This is too low! Try something higher.");
                } else {
                    System.out.println("This is too high! Try something lower.");
                }

                if (chance > 0) {
                    System.out.println("Attempts left: " + chance);
                }
            }
            if (!guess) {
                System.out.println("Your attempt is over !!! The number was: " + secret);
            }
            System.out.println("Your current score: " + score);
            System.out.print("\nDo you want to play again? (yes/no): ");
            String choice = input.next();
            continueplay= choice.equalsIgnoreCase("y");
        }

        System.out.println("\n~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println(" Yeahh, Game Over! Final Score: " + score);
        System.out.println(" Thanks for playing.");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        
        input.close();
    }
}
