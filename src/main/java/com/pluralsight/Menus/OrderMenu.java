
package com.pluralsight.Menus;

import com.pluralsight.Models.MenuItem;
import com.pluralsight.Addons.Drink;
import com.pluralsight.Addons.GarlicKnots;
import com.pluralsight.Utilities.InputHelper;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Holds everything the customer has ordered.
 */
public class OrderMenu {

    private final List<MenuItem> items = new ArrayList<>();

    /**
     * Adds a drink to the order.
     */
    public static void addDrink(Scanner scanner, OrderMenu order) {

        System.out.println("\n--- DRINK MENU ---");
        System.out.println("1. Water - $1.50");
        System.out.println("2. Soda - $2.00");
        System.out.println("3. Lemonade - $2.50");
        System.out.println("0. Cancel");

        System.out.print("Choose a drink: ");
        int choice = InputHelper.getInt(scanner);

        switch (choice) {
            case 1:
                order.addItem(new Drink(
                        "Water", "Regular",
                        new BigDecimal("1.50")));
                break;

            case 2:
                order.addItem(new Drink(
                        "Soda", "Regular",
                        new BigDecimal("2.00")));
                break;

            case 3:
                order.addItem(new Drink(
                        "Lemonade", "Regular",
                        new BigDecimal("2.50")));
                break;

            case 0:
                return;

            default:
                System.out.println("Invalid drink choice.");
                return;
        }

        System.out.println("Drink added successfully!");
    }

    /**
     * Adds garlic knots to the order.
     */
    public static void addGarlicKnots(
            Scanner scanner, OrderMenu order) {

        System.out.println("\n--- GARLIC KNOTS ---");
        System.out.println("Price per order: $5.99");
        System.out.print("How many orders would you like? ");

        int quantity = InputHelper.getInt(scanner);

        if (quantity <= 0) {
            System.out.println("Please enter a quantity greater than zero.");
            return;
        }

        order.addItem((MenuItem) new GarlicKnots(
                quantity,
                new BigDecimal("5.99")
        ));

        System.out.println("Garlic knots added successfully!");
    }

    /**
     * Displays all items and the order total.
     */
    public static void displayOrder(OrderMenu order) {

        System.out.println("\n========== YOUR ORDER ==========");

        if (order.items.isEmpty()) {
            System.out.println("Your order is currently empty.");
            return;
        }

        for (int i = 0; i < order.items.size(); i++) {

            MenuItem item = order.items.get(i);

            System.out.println((i + 1) + ". "
                    + item.getDescription());

            System.out.println("   Price: $"
                    + item.getPrice());
        }

        System.out.println("--------------------------------");
        System.out.println("TOTAL: $" + order.getTotalPrice());
        System.out.println("================================");
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public List<MenuItem> getItems() {
        return new ArrayList<>(items);
    }

    public BigDecimal getTotalPrice() {

        BigDecimal total = BigDecimal.ZERO;

        for (MenuItem item : items) {
            total = total.add(item.getPrice());
        }

        return total;
    }

    /**
     * An order must contain at least one item.
     */
    public boolean isValid() {
        return !items.isEmpty();
    }
}
