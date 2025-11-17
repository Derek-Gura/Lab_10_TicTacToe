import java.util.Scanner;

public class SafeInput {

    // Method to get an integer in a specific range
    public static int getRangedInt(Scanner console, String prompt, int low, int high) {
        int value;
        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            while (!console.hasNextInt()) {
                System.out.print("Invalid input. " + prompt + " [" + low + " - " + high + "]: ");
                console.next();
            }
            value = console.nextInt();
        } while (value < low || value > high);
        return value;
    }

    // Method to get a Yes/No confirmation
    public static boolean getYNConfirm(Scanner console, String prompt) {
        String input;
        do {
            System.out.print(prompt + " [Y/N]: ");
            input = console.next().trim().toUpperCase();
        } while (!input.equals("Y") && !input.equals("N"));
        return input.equals("Y");
    }
}