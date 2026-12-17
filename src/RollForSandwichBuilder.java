import java.util.Scanner;

import components.rollforsandwich.RollForSandwich;
import components.rollforsandwich.RollForSandwich1;

/**
 * Builder class for RollForSandwich. The user picks each component instead of
 * rolling for it.
 *
 * @author Cassie Yuan
 */
public final class RollForSandwichBuilder {

    /**
     * Private constructor.
     */
    private RollForSandwichBuilder() {
    }

    /**
     * Asks the user for one component until they enter something.
     *
     * @param scanner
     *            the scanner to read the choice from
     * @param component
     *            the name of the component to ask for
     * @return the choice, or "" if there is no more input
     */
    private static String choose(Scanner scanner, String component) {
        String choice = "";
        System.out.println("Choose " + component + ": ");
        while (choice.isEmpty() && scanner.hasNextLine()) {
            choice = scanner.nextLine().trim();
            if (choice.isEmpty()) {
                System.out.println("Please enter something for " + component
                        + ": ");
            }
        }
        return choice;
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

        System.out.println("Welcome to the Roll For Sandwich Builder!");

        sandwich.setBread(choose(scanner, "bread"));
        sandwich.setProtein(choose(scanner, "protein"));
        sandwich.setCheese(choose(scanner, "cheese"));
        sandwich.setWildCard(choose(scanner, "wild card ingredient"));
        sandwich.setSauce(choose(scanner, "sauce"));

        System.out.println();
        System.out.println("Your final sandwich: ");
        System.out.println(sandwich.fullSandwich());
        System.out.println(sandwich.rateSandwich());

        scanner.close();
    }
}
