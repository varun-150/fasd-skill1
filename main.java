// Experiment 1: Git Version Control
// Author: Student
// Description: Main Java file to demonstrate Git tracking

public class main {

    // Entry point of the program
    public static void main(String[] args) {

        // Print a welcome message
        System.out.println("Hello, Git Version Control!");

        // Simulate a simple feature
        String feature = "feature-update";
        System.out.println("Current branch work: " + feature);

        // Bug fix simulation
        int result = fixBug(10, 0);
        System.out.println("Bug fix result: " + result);
    }

    // Method to demonstrate a bug fix (avoid division by zero)
    public static int fixBug(int a, int b) {
        // Check for zero divisor before dividing
        if (b == 0) {
            System.out.println("Bug detected: Division by zero avoided!");
            return -1; // Return -1 as error code
        }
        return a / b; // Safe division
    }
}
