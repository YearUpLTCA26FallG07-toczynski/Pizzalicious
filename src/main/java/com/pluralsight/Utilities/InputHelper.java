
package com.pluralsight.Utilities;

import java.util.Scanner;

public class InputHelper {

    public static int getInt(Scanner scanner) {

        while (!scanner.hasNextInt()) {
            System.out.println("Invalid input! Please enter a number.");
            scanner.nextLine();
            System.out.print("Try again: ");
        }

        int number = scanner.nextInt();
        scanner.nextLine();

        return number;
    }
}
