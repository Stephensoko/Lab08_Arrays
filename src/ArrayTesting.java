// Step 0: Import necessary classes
import java.util.Random;
import java.util.Scanner;

public class ArrayTesting {

    public static void main(String[] args) {
        // Step 1a: Declare an array of 30 integers
        int[] dataPoints = new int[30];

        // Step 1b: Fill the array with random numbers from 1 to 50
        Random rnd = new Random();
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(50) + 1; // random number 1-50
        }

        // Step 1c: Display all the values in a single line separated by " | "
        System.out.println("Array values:");
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i]);
            if (i < dataPoints.length - 1) {
                System.out.print(" | "); // separate values with a pipe
            }
        }
        System.out.println(); // move to next line

        // Step 1d: Calculate sum and average
        int sum = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            sum += dataPoints[i];
        }
        double average = sum / (double) dataPoints.length;
        System.out.println("The sum of the array is: " + sum);
        System.out.println("The average of the array is: " + average);

        // Step 2e: Prompt user for a number between 1 and 50
        Scanner scanner = new Scanner(System.in);
        int userValue = getRangedInt(scanner, "Enter an integer between 1 and 50: ", 1, 50);

        // Count how many times the value occurs
        int count = 0;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == userValue) {
                count++;
            }
        }
        System.out.println("The value " + userValue + " appears " + count + " time(s) in the array.");

        // Prompt user for a number between 1 and 20
        int userValue2 = getRangedInt(scanner, "Enter an integer between 1 and 20: ", 1, 20);

        // Find first occurrence and break if found
        boolean found = false;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == userValue2) {
                System.out.println("The value " + userValue2 + " was found at array index " + i);
                found = true;
                break; // short-circuit the loop once found
            }
        }
        if (!found) {
            System.out.println("The value " + userValue2 + " was not found in the array.");
        }
    }

    // SafeInput method for ranged integer input
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retVal = 0;
        boolean done = false;
        do {
            System.out.print(prompt);
            if (pipe.hasNextInt()) {
                retVal = pipe.nextInt();
                if (retVal >= low && retVal <= high) {
                    done = true;
                } else {
                    System.out.println("Error: input not in range [" + low + " - " + high + "]");
                }
            } else {
                System.out.println("Error: invalid input. Not an integer.");
                pipe.next(); // clear invalid input
            }
        } while (!done);
        return retVal;
    }
}
