
package com.pluralsight.Menus;

import com.pluralsight.Addons.Drink;
import com.pluralsight.Addons.GarlicKnots;
import com.pluralsight.Interfaces.MenuItem;
import com.pluralsight.Models.Order;

import java.math.BigDecimal;
import java.util.Scanner;

import static com.pluralsight.ConsoleColors.*;

/**
 * Handles non-pizza order items and displaying the current order.
 */
public class OrderMenu {

    /** Prompts for a drink and adds it to the order. */
    public static void addDrink(Scanner scanner, Order order) {
        System.out.print("Enter drink name: ");
        String name = scanner.nextLine();

        System.out.print("Enter drink size: ");
        String size = scanner.nextLine();

        System.out.print("Enter drink price: ");
        BigDecimal price = scanner.nextBigDecimal();
        scanner.nextLine();

        order.addItem(new Drink(name, size, price));
        System.out.println(GREEN + "Drink added!" + RESET);
    }

    /** Prompts for garlic knots and adds them to the order. */
    public static void addGarlicKnots(Scanner scanner, Order order) {
        System.out.print("How many orders of garlic knots? ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        if (quantity <= 0) {
            System.out.println(RED + "Quantity must be greater than zero." + RESET);
            return;
        }

        order.addItem(new GarlicKnots(quantity, new BigDecimal("5.00")));
        System.out.println(GREEN + "Garlic knots added!" + RESET);
    }

    /** Prints each item and the current order total. */
    public static void displayOrder(Order order) {
        System.out.println(BOLD + CYAN + "\n========== YOUR ORDER ==========" + RESET);

        for (MenuItem item : order.getItems()) {
            System.out.println(item.getDescription());
            System.out.println(YELLOW + "Price: $" + item.getPrice() + RESET);
            System.out.println("--------------------------------");
        }

        System.out.println(BOLD + GREEN + "TOTAL: $" + order.getTotalPrice() + RESET);
        System.out.println(CYAN + "================================" + RESET);
    }
}
