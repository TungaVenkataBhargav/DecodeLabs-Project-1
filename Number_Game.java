import java.util.*;
// First project from Decode_labs
public class Number_Game {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String choice;
        do {
            Random random = new Random();
            int number;
            number = random.nextInt(100) + 1;
            System.out.println("The random number generated...!");
            int guess, attempts, maxChances;
            boolean guessedcorrectly = false;
            attempts = 0;
            maxChances = 5;

            do {
                System.out.print("Enter your guessed number:");
                if (sc.hasNextInt()){
                    guess = sc.nextInt();
                    if (guess < 1 || guess > 100) {
                        System.out.println("Enter number from 1 to 100");
                        continue;
                    }

                    attempts++;

                    if (guess > number) {
                        System.out.println("The number you guessed is high");
                    } else if (guess < number) {
                        System.out.println("The number you guessed is low");

                    } else {
                        guessedcorrectly = true;
                        System.out.println("You guessed the correct number! in " + attempts);
                        break;
                    }
                }
            } while (attempts < maxChances);
            if (!guessedcorrectly) {
                System.out.println("Game Over!");
                System.out.println("The number was: " + number);
            }
            System.out.println("Do you want to play again?(yes/no)");
            choice = sc.next();
        } while (choice.equalsIgnoreCase("yes"));
        System.out.println("Thanks for playing...!");
        sc.close();
    }
}

