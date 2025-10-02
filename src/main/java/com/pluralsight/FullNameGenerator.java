package com.pluralsight;

import java.util.Scanner;

public class FullNameGenerator {
    public static void main(String[] args) {
        // Create Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // Display initial prompt to the user
        System.out.println("Please enter your name");

        // Prompt for first name and trim whitespace
        System.out.print("First name: ");
        String firstName = scanner.nextLine().trim();

        // Prompt for middle name and trim whitespace
        System.out.print("Middle name: ");
        String middleName = scanner.nextLine().trim();

        // Prompt for last name and trim whitespace
        System.out.print("Last name: ");
        String lastName = scanner.nextLine().trim();

        // Prompt for suffix and trim whitespace
        System.out.print("Suffix: ");
        String suffix = scanner.nextLine().trim();

        // Close scanner to prevent resource leak
        scanner.close();

        // Initialize fullName with first name
        String fullName = firstName;

        // Add middle name if provided (non-empty after trimming)
        if (!middleName.isEmpty()) {
            fullName += " " + middleName;
        }

        // Add last name (required field)
        fullName += " " + lastName;

        // Add suffix with preceding comma if provided
        if (!suffix.isEmpty()) {
            fullName += ", " + suffix;
        }

        // Display the final formatted full name
        System.out.println("\nFull name: " + fullName);

    }
}
