package com.pluralsight;

import java.util.Scanner;

public class FullNameParser {
    public static void main(String[] args) {
        // Step 1: Initialize a Scanner object to read input from the console
        Scanner scanner = new Scanner(System.in);

        // Step 2: Prompt the user to enter their name
        System.out.print("Please enter your name: ");

        // Step 3: Read the user's input and immediately trim leading/trailing spaces
        String fullName = scanner.nextLine().trim();

        // Step 4: Close the scanner as we have the input we need
        scanner.close();

        // Step 5: Split the trimmed full name into an array of strings (parts)
        // We use a space (" ") as the delimiter.
        String[] nameParts = fullName.split(" ");

        // Step 6: Initialize variables for the individual name pieces
        String firstName = "";
        String middleName = "(none)"; // Default to "(none)"
        String lastName = "";

        // Step 7: Determine the format based on the number of parts (words)
        // The problem states the name will be either "first last" (2 parts) or "first middle last" (3 parts).

        if (nameParts.length == 2) {
            // Case 1: "first last" format (e.g., Dana Wyatt)

            // The first element is the first name
            firstName = nameParts[0];

            // The second element is the last name
            lastName = nameParts[1];

            // middleName remains the default "(none)"

        } else if (nameParts.length == 3) {
            // Case 2: "first middle last" format (e.g., Dana L. Wyatt)

            // The first element is the first name
            firstName = nameParts[0];

            // The second element is the middle name
            middleName = nameParts[1];

            // The third element is the last name
            lastName = nameParts[2];

        } else {
            // Handle unexpected input (e.g., just one word or more than three words)
            System.out.println("\nError: The name entered must be in 'first last' or 'first middle last' format.");
            return; // Exit the main method
        }

        // Step 8: Display the individual parsed name pieces
        System.out.println("First name: " + firstName);
        System.out.println("Middle name: " + middleName);
        System.out.println("Last name: " + lastName);
    }
}
