
package com.pluralsight.Menus;

import com.pluralsight.Models.Order;
import com.pluralsight.Models.Pizza;
import com.pluralsight.Models.Topping;
import com.pluralsight.Specials.MargheritaPizza;
import com.pluralsight.Specials.VeggiePizza;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

import static com.pluralsight.ConsoleColors.*;

/**
 * Handles all customer choices related to building and customizing pizzas.
 */
public class PizzaMenu {

    /**
     * Collects the size, crust, toppings, and stuffed-crust choice.
     */
    public static void addPizza(Scanner scanner, Order order) {
        System.out.println("\nChoose Pizza Size:");
        System.out.println("1. Personal - $8.00");
        System.out.println("2. Medium - $12.00");
        System.out.println("3. Large - $16.00");

        int sizeChoice = scanner.nextInt();
        scanner.nextLine();

        String size;
        BigDecimal price;

        switch (sizeChoice) {
            case 1:
                size = "Personal";
                price = new BigDecimal("8.00");
                break;
            case 2:
                size = "Medium";
                price = new BigDecimal("12.00");
                break;
            case 3:
                size = "Large";
                price = new BigDecimal("16.00");
                break;
            default:
                System.out.println(RED + "Invalid size." + RESET);
                return;
        }

        System.out.println("\nChoose Crust:");
        System.out.println("1. Thin");
        System.out.println("2. Regular");
        System.out.println("3. Thick");
        System.out.println("4. Cauliflower");

        int crustChoice = scanner.nextInt();
        scanner.nextLine();

        String crust;

        switch (crustChoice) {
            case 1: crust = "Thin"; break;
            case 2: crust = "Regular"; break;
            case 3: crust = "Thick"; break;
            case 4: crust = "Cauliflower"; break;
            default:
                System.out.println(RED + "Invalid crust." + RESET);
                return;
        }

        // Create the pizza after valid size and crust choices.
        Pizza pizza = new Pizza(size, crust, price, new BigDecimal("2.00"));

        // Allow the customer to customize the toppings.
        customizeRegularPizza(scanner, pizza);

        System.out.print("Would you like stuffed crust? (yes/no): ");
        String stuffed = scanner.nextLine();

        if (stuffed.equalsIgnoreCase("yes")) {
            pizza.setStuffedCrust(true);
        }

        order.addItem(pizza);
        System.out.println(GREEN + "Pizza added to your order!" + RESET);
    }

    /**
     * Shows regular topping choices and allows toppings to be removed.
     */
    private static void customizeRegularPizza(Scanner scanner, Pizza pizza) {
        boolean addingToppings = true;

        while (addingToppings) {
            System.out.println("\nAvailable Toppings:");
            System.out.println("1. Pepperoni (Premium - $1.00)");
            System.out.println("2. Sausage (Premium - $1.00)");
            System.out.println("3. Mozzarella (Premium - $1.00)");
            System.out.println("4. Mushrooms (Regular - Free)");
            System.out.println("5. Onions (Regular - Free)");
            System.out.println("6. Green Peppers (Regular - Free)");
            System.out.println("7. Remove a topping");
            System.out.println("0. Finish Toppings");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    addTopping(pizza, "Pepperoni", "PREMIUM", "1.00");
                    break;
                case 2:
                    addTopping(pizza, "Sausage", "PREMIUM", "1.00");
                    break;
                case 3:
                    addTopping(pizza, "Mozzarella", "PREMIUM", "1.00");
                    break;
                case 4:
                    addTopping(pizza, "Mushrooms", "REGULAR", "0.00");
                    break;
                case 5:
                    addTopping(pizza, "Onions", "REGULAR", "0.00");
                    break;
                case 6:
                    addTopping(pizza, "Green Peppers", "REGULAR", "0.00");
                    break;
                case 7:
                    removeTopping(scanner, pizza);
                    break;
                case 0:
                    addingToppings = false;
                    break;
                default:
                    System.out.println(RED + "Invalid option." + RESET);
            }
        }
    }

    /**
     * Displays signature pizzas and adds the selected pizza to the order.
     */
    public static void addSignaturePizza(Scanner scanner, Order order) {
        System.out.println("\n===== SIGNATURE PIZZAS =====");
        System.out.println("1. Margherita Pizza");
        System.out.println("2. Veggie Pizza");
        System.out.println("0. Back to Main Menu");
        System.out.print("Choose a pizza: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        Pizza pizza;

        switch (choice) {
            case 1:
                pizza = new MargheritaPizza();
                break;
            case 2:
                pizza = new VeggiePizza();
                break;
            case 0:
                return;
            default:
                System.out.println(RED + "Invalid choice!" + RESET);
                return;
        }

        // Signature pizzas start with preset toppings but remain customizable.
        customizeSignaturePizza(scanner, pizza);

        order.addItem(pizza);
        System.out.println(GREEN + "Signature pizza added to your order!" + RESET);
    }

    /**
     * Allows customers to remove preset toppings or add extra toppings.
     */
    private static void customizeSignaturePizza(Scanner scanner, Pizza pizza) {
        boolean customizing = true;

        while (customizing) {
            System.out.println("\n===== CUSTOMIZE PIZZA =====");
            System.out.println("1. Remove a topping");
            System.out.println("2. Add a topping");
            System.out.println("0. Finish customization");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    removeTopping(scanner, pizza);
                    break;
                case 2:
                    addExtraTopping(scanner, pizza);
                    break;
                case 0:
                    customizing = false;
                    break;
                default:
                    System.out.println(RED + "Invalid option!" + RESET);
            }
        }
    }

    /**
     * Shared method used by both regular and signature pizzas.
     */
    private static void removeTopping(Scanner scanner, Pizza pizza) {
        List<Topping> toppings = pizza.getToppings();

        if (toppings.isEmpty()) {
            System.out.println(YELLOW + "There are no toppings to remove." + RESET);
            return;
        }

        System.out.println("\nCurrent Toppings:");

        for (int i = 0; i < toppings.size(); i++) {
            System.out.println((i + 1) + ". " + toppings.get(i).getName());
        }

        System.out.print("Enter the number of the topping to remove: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice >= 1 && choice <= toppings.size()) {
            Topping removed = toppings.get(choice - 1);
            pizza.removeTopping(removed);

            System.out.println(GREEN + removed.getName() + " removed!" + RESET);
        } else {
            System.out.println(RED + "Invalid topping number." + RESET);
        }
    }

    /**
     * Adds a topping using its name, category, and price.
     */
    private static void addTopping(
            Pizza pizza, String name, String category, String price) {

        pizza.addTopping(
                new Topping(name, category, new BigDecimal(price))
        );

        System.out.println(GREEN + name + " added!" + RESET);
    }

    /**
     * Displays extra topping choices for signature pizzas.
     */
    private static void addExtraTopping(Scanner scanner, Pizza pizza) {
        System.out.println("\nAvailable Extra Toppings:");
        System.out.println("1. Pepperoni (Premium - $1.00)");
        System.out.println("2. Sausage (Premium - $1.00)");
        System.out.println("3. Mushrooms (Regular - Free)");
        System.out.println("4. Onions (Regular - Free)");
        System.out.println("5. Mozzarella (Premium - $1.00)");
        System.out.print("Choose a topping: ");

        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1: addTopping(pizza, "Pepperoni", "PREMIUM", "1.00"); break;
            case 2: addTopping(pizza, "Sausage", "PREMIUM", "1.00"); break;
            case 3: addTopping(pizza, "Mushrooms", "REGULAR", "0.00"); break;
            case 4: addTopping(pizza, "Onions", "REGULAR", "0.00"); break;
            case 5: addTopping(pizza, "Mozzarella", "PREMIUM", "1.00"); break;
            default:
                System.out.println(RED + "Invalid topping!" + RESET);
        }
    }
}
