import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();

        System.out.println("=== Craps Game ===");
        boolean playAgain = true;

        while (playAgain) {
            // initial roll
            int die1 = rollDie(rnd);
            int die2 = rollDie(rnd);
            int sum = die1 + die2;

            System.out.printf("Roll: die1 = %d, die2 = %d, sum = %d%n", die1, die2, sum);

            // immediate outcomes
            if (sum == 2 || sum == 3 || sum == 12) {
                System.out.println("Result: Craps! You crapped out. (Loss)");
            } else if (sum == 7 || sum == 11) {
                System.out.println("Result: Natural! You win.");
            } else {
                // establish the point
                int point = sum;
                System.out.printf("Result: Point is established at %d. Now rolling until you make the point or roll a 7.%n", point);

                boolean roundOver = false;
                while (!roundOver) {
                    die1 = rollDie(rnd);
                    die2 = rollDie(rnd);
                    sum = die1 + die2;
                    System.out.printf("Roll: die1 = %d, die2 = %d, sum = %d -> ", die1, die2, sum);

                    if (sum == point) {
                        System.out.println("Made point and won!");
                        roundOver = true;
                    } else if (sum == 7) {
                        System.out.println("Got a seven and lost.");
                        roundOver = true;
                    } else {
                        System.out.println("Trying for point...");
                    }
                }
            }

            // prompt to play again
            System.out.print("Play again? (y/n): ");
            String resp = sc.next().trim().toLowerCase();
            playAgain = resp.startsWith("y");
            System.out.println();
        }

        System.out.println("Thank you for playing craps. Goodbye!");
        sc.close();
    }

    private static int rollDie(Random rnd) {
        return rnd.nextInt(6) + 1;
    }
}
