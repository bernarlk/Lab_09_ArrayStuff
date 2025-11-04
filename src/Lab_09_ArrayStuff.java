import java.util.Random;
import java.util.Scanner;

public class Lab_09_ArrayStuff {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rnd = new Random();

        // ---------- Part 1 ----------
        // Task 1: Declare an array of type int named dataPoints with length 100
        int[] dataPoints = new int[100];

        // Task 2: Fill array with random values between 1 and 100
        for (int i = 0; i < dataPoints.length; i++) {
            dataPoints[i] = rnd.nextInt(100) + 1; // 1–100 inclusive
        }

        // Task 3: Display all values separated by " | "
        System.out.println("\nData Points (values separated by |):");
        for (int i = 0; i < dataPoints.length; i++) {
            System.out.print(dataPoints[i]);
            if (i < dataPoints.length - 1) {
                System.out.print(" | ");
            }
        }
        System.out.println(); // new line

        // Task 4: Calculate sum and average
        int sum = 0;
        for (int value : dataPoints) {
            sum += value;
        }
        double average = (double) sum / dataPoints.length;

        System.out.printf("\nThe sum of all %d random values is: %d%n", dataPoints.length, sum);
        System.out.printf("The average of the random array dataPoints is: %.2f%n", average);

        // ---------- Part 2: Linear scan (search) ----------
        // Task 5: Prompt user for int between 1 and 100
        int userValue = getRangedInt(in, "Enter an integer value between 1 and 100: ", 1, 100);

        // Task 6: Count how many times the user's value appears
        int count = 0;
        for (int value : dataPoints) {
            if (value == userValue) {
                count++;
            }
        }
        System.out.printf("%nThe value %d was found %d time(s) in the array.%n", userValue, count);

        // Task 7: Find first occurrence (short-circuit search)
        int searchValue = getRangedInt(in, "\nEnter another value to find its first occurrence: ", 1, 100);
        int foundIndex = -1;
        for (int i = 0; i < dataPoints.length; i++) {
            if (dataPoints[i] == searchValue) {
                foundIndex = i;
                break; // short-circuit once found
            }
        }

        if (foundIndex != -1) {
            System.out.printf("The value %d was found at array index position %d.%n", searchValue, foundIndex);
        } else {
            System.out.printf("The value %d was NOT found in the array.%n", searchValue);
        }

        // Task 8: Find minimum and maximum
        int min = dataPoints[0];
        int max = dataPoints[0];
        for (int value : dataPoints) {
            if (value < min) min = value;
            if (value > max) max = value;
        }
        System.out.printf("%nMinimum value in the array is: %d%n", min);
        System.out.printf("Maximum value in the array is: %d%n", max);

        // Task 9: Call the getAverage() static method
        System.out.printf("%nAverage of dataPoints (via getAverage method) is: %.2f%n", getAverage(dataPoints));

        System.out.println("\nProgram complete. Goodbye!");
    }

    /**
     * Prompts the user for an integer within a specified range.
     * This simulates the SafeInput.getRangedInt() behavior from previous labs.
     */
    public static int getRangedInt(Scanner in, String prompt, int low, int high) {
        int value;
        do {
            System.out.print(prompt);
            while (!in.hasNextInt()) {
                System.out.print("Invalid input. Please enter an integer: ");
                in.next();
            }
            value = in.nextInt();
            if (value < low || value > high) {
                System.out.printf("Input must be between %d and %d.%n", low, high);
            }
        } while (value < low || value > high);
        return value;
    }

    /**
     * Static method that calculates and returns the average of an int array.
     */
    public static double getAverage(int[] values) {
        int total = 0;
        for (int value : values) {
            total += value;
        }
        return (double) total / values.length;
    }
}
