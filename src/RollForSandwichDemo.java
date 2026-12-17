import java.util.Scanner;

import components.rollforsandwich.RollForSandwich;
import components.rollforsandwich.RollForSandwich1;

/**
 * Demonstration of the RollForSandwich. The user rolls for random sandwiches
 * until they get one they want to eat.
 *
 * @author Cassie Yuan
 */
public final class RollForSandwichDemo {

    /**
     * Private constructor.
     */
    private RollForSandwichDemo() {
    }

    /**
     * Asks the user a yes or no question until they answer it.
     *
     * @param scanner
     *            the scanner to read the answer from
     * @param question
     *            the question to ask
     * @return true if the answer is yes, false if it is no or there is no more
     *         input
     */
    private static boolean saysYes(Scanner scanner, String question) {
        String answer = "";
        System.out.print(question + " (yes/no): ");
        while (answer.isEmpty() && scanner.hasNextLine()) {
            answer = scanner.nextLine().trim().toLowerCase();
            if (!answer.matches("y|yes|n|no")) {
                answer = "";
                System.out.print("Please type yes or no: ");
            }
        }
        return answer.startsWith("y");
    }

    /**
     * Main method.
     *
     * @param args
     *            command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RollForSandwich sandwich = new RollForSandwich1();

        System.out.println("Welcome to Roll For Sandwich!");

        boolean rolling = saysYes(scanner,
                "Do you want to roll for a sandwich?");
        while (rolling) {
            sandwich.rollAll();
            System.out.println();
            System.out.println(sandwich.fullSandwich());
            System.out.println(sandwich.rateSandwich());
            System.out.println();
            rolling = saysYes(scanner, "Do you want to roll again?");
        }

        System.out.println();
        if (sandwich.isComplete()) {
            sandwich.eatsWhole();
            System.out.println("You ate the whole sandwich. Yum!");
        } else {
            System.out.println(
                    "No sandwich today. Come back when you're hungry!");
        }

        scanner.close();
    }
}
