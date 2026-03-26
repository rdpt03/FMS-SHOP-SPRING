
/*
 * SafeScanner.java
 * ----------------
 * Utility class for safe console input in interactive Java applications.
 *
 * Features:
 * - Handles user input for String, int, long, and double.
 * - Always reads the entire line (nextLine), avoiding Scanner ghost inputs.
 * - Provides automatic input validation with retry loops.
 * - Does not require passing Scanner objects around the application.
 * - Optional close() method to cleanly close the internal Scanner.
 *
 * Usage Example:
 *   SafeScanner safe = new SafeScanner();
 *   int choice = safe.nextInt("Enter your choice: ");
 *   double price = safe.nextDouble("Enter price (>0): ");
 *   String name = safe.nextLine("Enter name: ");
 *
 * Notes:
 * - Designed for interactive console applications.
 * - Helps prevent common issues with mixing nextInt()/nextDouble() and nextLine().
 * - All input is trimmed automatically.
 */

package fr.fms.SpringShopJpa.helper;

import java.util.Scanner;

public class SafeInputReader {

    private static final Scanner SC = new Scanner(System.in);

    /** Reads a full line from the console and trims it */
    public static String askString(String prompt) {
        System.out.print(prompt);
        return SC.nextLine().trim();
    }

    /** Reads an integer from the console safely */
    public static int askInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(askString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Invalid integer. Please try again.");
            }
        }
    }


    /** Reads an integer with min and max validation */
    public static int askInt(String prompt, int min, int max) {
        while (true) {
            int value = askInt(prompt);
            if (value >= min && value <= max) return value;
            System.out.println("Please enter a number between " + min + " and " + max + ".");
        }
    }

    public static long askLong(String prompt) {
        while (true) {
            try {
                return Long.parseLong(askString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Invalid long. Please try again.");
            }
        }
    }

    /** Reads an integer with min and max validation */
    public static long askLong(String prompt, long min, long max) {
        while (true) {
            long value = askLong(prompt);
            if (value >= min && value <= max) return value;
            System.out.println("Please enter a number between " + min + " and " + max + ".");
        }
    }

    /** Reads a double from the console safely */
    public static double askDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(askString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Please try again.");
            }
        }
    }

    /** Reads a double with min and max validation */
    public static double askDouble(String prompt, double min, double max) {
        while (true) {
            double value = askDouble(prompt);
            if (value >= min && value <= max) return value;
            System.out.println("Please enter a number between " + min + " and " + max + ".");
        }
    }

    /** Waits for the user to press Enter */
    public static void waitForEnter(String prompt) {
        System.out.print(prompt);
        SC.nextLine();
        cleanScreen();
    }

    public static void cleanScreen(){
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    /** Optional: closes the Scanner (only at end of program) */
    public static void close() {
        SC.close();
    }
}

