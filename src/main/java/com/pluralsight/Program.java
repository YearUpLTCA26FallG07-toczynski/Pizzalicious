package com.pluralsight;

import com.pluralsight.models.*;
import com.pluralsight.interfaces.MenuItem;

import java.math.BigDecimal;
import java.util.Scanner;

public class Program {

    // TEXT COLORS
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";
    public static final String WHITE = "\u001B[37m";

    // BOLD TEXT
    public static final String BOLD = "\u001B[1m";

    // BACKGROUND COLORS
    public static final String BG_RED = "\u001B[41m";
    public static final String BG_GREEN = "\u001B[42m";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Order order = new Order();

        boolean running = true;

        System.out.println("\u001B[0;37m                  \u001B[0;90m░\u001B[0;93m▓\u001B[0;90m░\u001B[0;37m                                                               \u001B[0;90m░\u001B[0;93m▓\u001B[0;90m░\u001B[0;37m                       \u001B[0;90m░\u001B[0;93m▓\u001B[0;90m░\u001B[0;37m                                             \u001B[0m\n" +
                "\u001B[0;96m███▄▄▄▄▄\u001B[0;96;46m▄\u001B[0;96m██\u001B[0;96;46m▄\u001B[0;36m▄\u001B[0;37m    \u001B[0;90m█\u001B[0;93m▒█▒\u001B[0;90m▒░\u001B[0;37m   \u001B[0;96m▄▄▄▄▄▄\u001B[0;97;47m▄▄\u001B[0;30;46m▓\u001B[0;36m░\u001B[0;37m   \u001B[0;96m▄▄▄▄▄▄\u001B[0;97;47m▄▄\u001B[0;30;46m▓\u001B[0;36m░\u001B[0;37m     \u001B[0;36m▄\u001B[0;96m▄▄▄▄▄\u001B[0;96;46m▄\u001B[0;96m██\u001B[0;96;46m▄\u001B[0;36m▄\u001B[0;37m \u001B[0;96m██▓▒\u001B[0;37m             \u001B[0;90m█\u001B[0;93m▒█▒\u001B[0;90m▒░\u001B[0;37m     \u001B[0;36m▄\u001B[0;96m▄▄▄▄▄\u001B[0;96;46m▄\u001B[0;96m██\u001B[0;96;46m▄\u001B[0;36m▄\u001B[0;37m    \u001B[0;90m█\u001B[0;93m▒█▒\u001B[0;90m▒░\u001B[0;37m    \u001B[0;90m▄\u001B[0;36m▄\u001B[0;96m▄▄▄▄▄\u001B[0;36m▄▄\u001B[0;37m     \u001B[0;90m▄\u001B[0;36m▄\u001B[0;96m▄▄\u001B[0;37m    \u001B[0;36m▄\u001B[0;37m      \u001B[0;36m░\u001B[0;30;46m▓\u001B[0;97;47m▄▄\u001B[0;96m▄▄▄▄▄▄\u001B[0m\n" +
                "\u001B[0;96m█\u001B[0;96;46m██\u001B[0;97;47m██\u001B[0;96;46m█\u001B[0;97;47m█\u001B[0;96;46m█████▓\u001B[0;37m \u001B[0;93m▀▀█\u001B[0;97m██\u001B[0;93m███▓▀▀\u001B[0;37m \u001B[0;96m▒▓▓\u001B[0;96;46m█\u001B[0;96m██\u001B[0;96;46m███▄\u001B[0;36m▄\u001B[0;37m  \u001B[0;96m▒▓▓\u001B[0;96;46m█\u001B[0;96m██\u001B[0;96;46m███▄\u001B[0;36m▄\u001B[0;37m  \u001B[0;36m▄\u001B[0;96;46m██\u001B[0;97;47m██\u001B[0;96;46m█\u001B[0;97;47m█\u001B[0;96;46m█████▓\u001B[0;37m \u001B[0;96m█\u001B[0;96;46m██\u001B[0;97;47m█\u001B[0;37m          \u001B[0;93m▀▀█\u001B[0;97m██\u001B[0;93m███▓▀▀\u001B[0;37m \u001B[0;36m▄\u001B[0;96;46m██\u001B[0;97;47m██\u001B[0;96;46m█\u001B[0;97;47m█\u001B[0;96;46m█████▓\u001B[0;37m \u001B[0;93m▀▀█\u001B[0;97m██\u001B[0;93m███▓▀▀\u001B[0;37m \u001B[0;36m▄\u001B[0;96;46m██\u001B[0;97;47m██\u001B[0;96;46m█\u001B[0;97;47m█\u001B[0;96;46m███▄\u001B[0;36m▄\u001B[0;37m  \u001B[0;36m▄\u001B[0;96;46m██\u001B[0;97;47m██\u001B[0;36m▌\u001B[0;37m  \u001B[0;36m▐\u001B[0;96;46m█▄\u001B[0;36m▄\u001B[0;37m   \u001B[0;36m▄\u001B[0;96;46m▄███\u001B[0;96m██\u001B[0;96;46m█\u001B[0;96m▓▓▒\u001B[0m\n" +
                "\u001B[0;96m▒▓\u001B[0;96;46m█▓\u001B[0;37m    \u001B[0;36m▐\u001B[0;96;46m███\u001B[0;36m█\u001B[0;37m  \u001B[0;90m▀\u001B[0;93m▄████▓▄\u001B[0;90m▀\u001B[0;37m       \u001B[0;36m▄\u001B[0;96;46m▄███\u001B[0;96m▓▒\u001B[0;37m      \u001B[0;36m▄\u001B[0;96;46m▄███\u001B[0;96m▓▒\u001B[0;37m \u001B[0;96m▒▓\u001B[0;96;46m█▓\u001B[0;96m▀\u001B[0;37m   \u001B[0;36m▀\u001B[0;96;46m███▒\u001B[0;37m \u001B[0;36m█\u001B[0;96m▓\u001B[0;96;46m█▓\u001B[0;37m           \u001B[0;90m▀\u001B[0;93m▄████▓▄\u001B[0;90m▀\u001B[0;37m  \u001B[0;36m██\u001B[0;96;46m█▓\u001B[0;37m    \u001B[0;36m▄\u001B[0;96;46m███▒\u001B[0;37m  \u001B[0;90m▀\u001B[0;93m▄████▓▄\u001B[0;90m▀\u001B[0;37m  \u001B[0;96m▒▓\u001B[0;96;46m█▓\u001B[0;90;46m▄\u001B[0;90m▀▀\u001B[0;90;46m▄\u001B[0;96;46m▒███\u001B[0;36m▌\u001B[0;37m \u001B[0;96m▒▓\u001B[0;96;46m█▓\u001B[0;90;46m▄\u001B[0;37m   \u001B[0;36m▐\u001B[0;96;46m███\u001B[0;36m▌\u001B[0;37m \u001B[0;96m▒▓\u001B[0;96;46m███▄\u001B[0;36m▄\u001B[0;37m     \u001B[0m\n" +
                "\u001B[0;96m▓\u001B[0;96;46m▓▓▒\u001B[0;37m  \u001B[0;36m▄\u001B[0;96m▄\u001B[0;96;46m▄▓▓\u001B[0;36m▀\u001B[0;37m  \u001B[0;90m▄\u001B[0;93;47m▀▀\u001B[0;96m▄▄▄▄▄\u001B[0;93;47m▀▀\u001B[0;90m▄\u001B[0;37m   \u001B[0;36m▄\u001B[0;96;46m░▒▓▓██▀\u001B[0;36m▀\u001B[0;37m    \u001B[0;36m▄\u001B[0;96;46m░▒▓▓██▀\u001B[0;36m▀\u001B[0;37m  \u001B[0;96m▓\u001B[0;96;46m▓▓▒\u001B[0;37m     \u001B[0;96;46m▓▓░\u001B[0;36m█\u001B[0;37m \u001B[0;96m▓\u001B[0;96;46m▓▓▒\u001B[0;37m          \u001B[0;90m▄\u001B[0;93;47m▀▀\u001B[0;96m▄▄▄▄▄\u001B[0;93;47m▀▀\u001B[0;90m▄\u001B[0;37m \u001B[0;96m▓\u001B[0;96;46m▓▓▒\u001B[0;37m   \u001B[0;36m▐\u001B[0;96m▓\u001B[0;96;46m▓▓░\u001B[0;36m▀\u001B[0;37m \u001B[0;90m▄\u001B[0;93;47m▀▀\u001B[0;96m▄▄▄▄▄\u001B[0;93;47m▀▀\u001B[0;90m▄\u001B[0;37m \u001B[0;96m▓\u001B[0;96;46m▓▓▒\u001B[0;37m    \u001B[0;36m▐\u001B[0;96;46m▓▓▓░\u001B[0;37m \u001B[0;96m▓\u001B[0;96;46m▓▓▒\u001B[0;36m▌\u001B[0;37m   \u001B[0;36m▐\u001B[0;96;46m▓▓▓░\u001B[0;37m  \u001B[0;36m▀\u001B[0;96;46m▀██▓▓▒░\u001B[0;36m▄\u001B[0;37m  \u001B[0m\n" +
                "\u001B[0;96m▒\u001B[0;96;46m░░░\u001B[0;37m \u001B[0;36m▓▀▀▀\u001B[0;90m▀\u001B[0;37m       \u001B[0;97;47m██\u001B[0;96;46m██\u001B[0;96m▓\u001B[0;37m     \u001B[0;36m█\u001B[0;96;46m░░░░\u001B[0;36m▀▀\u001B[0;37m      \u001B[0;36m█\u001B[0;96;46m░░░░\u001B[0;36m▀▀\u001B[0;37m     \u001B[0;96m▒\u001B[0;96;46m░░░\u001B[0;36m▌\u001B[0;96m░▒██\u001B[0;96;46m█▓▒░\u001B[0;37m \u001B[0;96m▒\u001B[0;96;46m░░░\u001B[0;36m▌\u001B[0;37m  \u001B[0;90m▄▄▄▄▄\u001B[0;37m     \u001B[0;97;47m██\u001B[0;96;46m██\u001B[0;96m▓\u001B[0;37m    \u001B[0;96m▒\u001B[0;96;46m░░░\u001B[0;36m▌\u001B[0;37m            \u001B[0;97;47m██\u001B[0;96;46m██\u001B[0;96m▓\u001B[0;37m    \u001B[0;96m▒\u001B[0;96;46m░░░\u001B[0;37m    \u001B[0;36m▐\u001B[0;96;46m█▓▒\u001B[0;36m▓\u001B[0;37m \u001B[0;96m▒\u001B[0;96;46m░░░\u001B[0;37m    \u001B[0;36m▐\u001B[0;96;46m█▓▒\u001B[0;36m▓\u001B[0;37m     \u001B[0;36m▀▀\u001B[0;96;46m░░░░\u001B[0;36m█\u001B[0;37m \u001B[0m\n" +
                "\u001B[0;96m▒\u001B[0;36m███\u001B[0;37m             \u001B[0;96;46m▓▓▓▓\u001B[0;96m▓\u001B[0;37m    \u001B[0;30;46m▒░\u001B[0;36m███████\u001B[0;90;46m░▒█\u001B[0;37m \u001B[0;30;46m▒░\u001B[0;36m███████\u001B[0;90;46m░▒█\u001B[0;37m \u001B[0;96m▒\u001B[0;36m███\u001B[0;37m     \u001B[0;96;46m▓░\u001B[0;36m█▓\u001B[0;37m \u001B[0;90;46m▄\u001B[0;36m████▄▄█▓▒▒░░\u001B[0;37m    \u001B[0;96;46m▓▓▓▓\u001B[0;96m▓\u001B[0;37m    \u001B[0;36m▀████▄▄█▓▒▒░░\u001B[0;37m    \u001B[0;96;46m▓▓▓▓\u001B[0;96m▓\u001B[0;37m    \u001B[0;90;46m▌\u001B[0;36m███\u001B[0;90;46m▀\u001B[0;37m \u001B[0;90m▄\u001B[0;36m▄\u001B[0;96;46m▒▓░\u001B[0;36m█░\u001B[0;37m \u001B[0;90;46m▌\u001B[0;36m███\u001B[0;90;46m▀\u001B[0;37m \u001B[0;90m▄\u001B[0;36m▄\u001B[0;96;46m▒▓░\u001B[0;36m█░\u001B[0;37m \u001B[0;36m██████████\u001B[0;30;46m░▒\u001B[0m\n" +
                "\u001B[0;36m████\u001B[0;37m          \u001B[0;90m▄\u001B[0;36m▄▄\u001B[0;96;46m░░░░░\u001B[0;36m▄▄\u001B[0;90m▄\u001B[0;37m  \u001B[0;36m▀▀\u001B[0;90;46m▄▄\u001B[0;36m▓███▓\u001B[0;30;46m░\u001B[0;36m▓\u001B[0;37m  \u001B[0;36m▀▀\u001B[0;90;46m▄▄\u001B[0;36m▓███▓\u001B[0;30;46m░\u001B[0;36m▓\u001B[0;37m \u001B[0;36m█▓▒░\u001B[0;37m     \u001B[0;36m▓▒░░\u001B[0;37m   \u001B[0;90m▀\u001B[0;36m▀\u001B[0;90;46m▄\u001B[0;36m████▓▒░░\u001B[0;37m \u001B[0;90m▄\u001B[0;36m▄▄\u001B[0;96;46m░░░░░\u001B[0;36m▄▄\u001B[0;90m▄\u001B[0;37m    \u001B[0;36m▀▀████▓▒░░\u001B[0;37m \u001B[0;90m▄\u001B[0;36m▄▄\u001B[0;96;46m░░░░░\u001B[0;36m▄▄\u001B[0;90m▄\u001B[0;37m  \u001B[0;36m▀\u001B[0;90;46m▄\u001B[0;36m███\u001B[0;96;46m░░░░\u001B[0;90;46m▄\u001B[0;36m▀\u001B[0;37m   \u001B[0;36m▀\u001B[0;90;46m▄\u001B[0;36m███\u001B[0;96;46m░░░░\u001B[0;90;46m▄\u001B[0;36m▀\u001B[0;37m  \u001B[0;36m▓\u001B[0;30;46m░\u001B[0;36m▓███▓▀▀▀▀\u001B[0;37m \u001B[0m");

        while (running) {


            System.out.println(BOLD + CYAN + "\nMAIN MENU" + RESET);

            System.out.println(GREEN + "1. Add Pizza" + RESET);
            System.out.println(GREEN + "2. Add Drink" + RESET);
            System.out.println(GREEN + "3. Add Garlic Knots" + RESET);

            System.out.println(YELLOW + "4. View Order" + RESET);
            System.out.println(YELLOW + "5. Checkout" + RESET);
            System.out.println(PURPLE + "6. Signature Pizzas" + RESET);

            System.out.println(RED + "0. Exit" + RESET);

            System.out.print(BOLD + WHITE +
                    "\nChoose an option: " + RESET);


            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addPizza(scanner, order);
                    break;

                case 2:
                    addDrink(scanner, order);
                    break;

                case 3:
                    addGarlicKnots(scanner, order);
                    break;

                case 4:
                    displayOrder(order);
                    break;

                case 5:
                    if (order.isValid()) {
                        displayOrder(order);

                        try {
                            Receipt receipt = new Receipt();
                            receipt.saveReceipt(order);
                            System.out.println(BOLD + GREEN + "Thank you for ordering!" + RESET);
                            running = false;
                        } catch (Exception e) {
                            System.out.println(RED + "Could not save receipt: "
                                    + e.getMessage() + RESET);
                        }
                    } else {
                        System.out.println(
                                RED + "You must order a pizza, drink, or garlic knots." + RESET
                        );
                    }
                    break;

                case 6:
                    addSignaturePizza(scanner, order);
                    break;

                case 0:
                    running = false;
                    System.out.println(YELLOW + "Goodbye!" + RESET);
                    break;

                default:
                    System.out.println(RED + "Invalid option. Try again." + RESET);
            }
        }

        scanner.close();
    }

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

        Pizza pizza = new Pizza(
                size,
                crust,
                price,
                new BigDecimal("2.00")
        );

        System.out.println("\nAvailable Toppings:");
        System.out.println("1. Pepperoni (Premium - $1.00)");
        System.out.println("2. Sausage (Premium - $1.00)");
        System.out.println("3. Mozzarella (Premium - $1.00)");
        System.out.println("4. Mushrooms (Regular - Free)");
        System.out.println("5. Onions (Regular - Free)");
        System.out.println("6. Green Peppers (Regular - Free)");
        System.out.println("0. Finish Toppings");

        boolean addingToppings = true;

        while (addingToppings) {

            System.out.print("Choose topping: ");
            int toppingChoice = scanner.nextInt();
            scanner.nextLine();

            switch (toppingChoice) {

                case 1:
                    pizza.addTopping(new Topping(
                            "Pepperoni", "PREMIUM",
                            new BigDecimal("1.00")));
                    break;

                case 2:
                    pizza.addTopping(new Topping(
                            "Sausage", "PREMIUM",
                            new BigDecimal("1.00")));
                    break;

                case 3:
                    pizza.addTopping(new Topping(
                            "Mozzarella", "PREMIUM",
                            new BigDecimal("1.00")));
                    break;

                case 4:
                    pizza.addTopping(new Topping(
                            "Mushrooms", "REGULAR",
                            BigDecimal.ZERO));
                    break;

                case 5:
                    pizza.addTopping(new Topping(
                            "Onions", "REGULAR",
                            BigDecimal.ZERO));
                    break;

                case 6:
                    pizza.addTopping(new Topping(
                            "Green Peppers", "REGULAR",
                            BigDecimal.ZERO));
                    break;

                case 0:
                    addingToppings = false;
                    break;

                default:
                    System.out.println(RED + "Invalid topping." + RESET);
            }
        }

        System.out.print("Would you like stuffed crust? (yes/no): ");
        String stuffed = scanner.nextLine();

        if (stuffed.equalsIgnoreCase("yes")) {
            pizza.setStuffedCrust(true);
        }

        order.addItem(pizza);

        System.out.println(GREEN + "Pizza added to your order!" + RESET);
    }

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

    public static void addGarlicKnots(Scanner scanner, Order order) {

        System.out.print("How many orders of garlic knots? ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        if (quantity <= 0) {
            System.out.println(RED + "Quantity must be greater than zero." + RESET);
            return;
        }

        order.addItem(new GarlicKnots(
                quantity,
                new BigDecimal("5.00")
        ));

        System.out.println(GREEN + "Garlic knots added!" + RESET);
    }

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

        customizeSignaturePizza(scanner, pizza);
        order.addItem(pizza);

        System.out.println(GREEN + "Signature pizza added to your order!" + RESET);
    }

    public static void customizeSignaturePizza(Scanner scanner, Pizza pizza) {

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
                    if (pizza.getToppings().isEmpty()) {
                        System.out.println("There are no toppings to remove.");
                        break;
                    }

                    System.out.println("\nCurrent Toppings:");
                    for (int i = 0; i < pizza.getToppings().size(); i++) {
                        System.out.println((i + 1) + ". "
                                + pizza.getToppings().get(i).getName());
                    }

                    System.out.print("Enter topping number to remove: ");
                    int removeChoice = scanner.nextInt();
                    scanner.nextLine();

                    if (removeChoice >= 1
                            && removeChoice <= pizza.getToppings().size()) {
                        pizza.removeTopping(
                                pizza.getToppings().get(removeChoice - 1));
                        System.out.println(GREEN + "Topping removed!" + RESET);
                    } else {
                        System.out.println(RED + "Invalid topping!" + RESET);
                    }
                    break;

                case 2:
                    System.out.println("\nAvailable Extra Toppings:");
                    System.out.println("1. Pepperoni (Premium)");
                    System.out.println("2. Sausage (Premium)");
                    System.out.println("3. Mushrooms (Regular)");
                    System.out.println("4. Onions (Regular)");
                    System.out.println("5. Mozzarella (Premium)");
                    System.out.print("Choose a topping: ");

                    int addChoice = scanner.nextInt();
                    scanner.nextLine();

                    switch (addChoice) {
                        case 1:
                            pizza.addTopping(new Topping(
                                    "Pepperoni", "PREMIUM",
                                    new BigDecimal("1.00")));
                            break;
                        case 2:
                            pizza.addTopping(new Topping(
                                    "Sausage", "PREMIUM",
                                    new BigDecimal("1.00")));
                            break;
                        case 3:
                            pizza.addTopping(new Topping(
                                    "Mushrooms", "REGULAR",
                                    BigDecimal.ZERO));
                            break;
                        case 4:
                            pizza.addTopping(new Topping(
                                    "Onions", "REGULAR",
                                    BigDecimal.ZERO));
                            break;
                        case 5:
                            pizza.addTopping(new Topping(
                                    "Mozzarella", "PREMIUM",
                                    new BigDecimal("1.00")));
                            break;
                        default:
                            System.out.println(RED + "Invalid topping!" + RESET);
                    }
                    break;

                case 0:
                    customizing = false;
                    break;

                default:
                    System.out.println(RED + "Invalid option!" + RESET);
            }
        }
    }
}
