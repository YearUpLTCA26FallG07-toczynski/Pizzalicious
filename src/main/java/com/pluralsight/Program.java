package com.pluralsight;

import com.pluralsight.Utilities.InputHelper;
import com.pluralsight.Menus.OrderMenu;
import com.pluralsight.Menus.PizzaMenu;
import com.pluralsight.Models.Receipt;


import java.util.Scanner;

import static com.pluralsight.ConsoleColors.*;
/**
 * Starts the PIZZA-licious application and routes choices from the main menu.
 */
public class Program {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OrderMenu order = new OrderMenu();
        boolean running = true;

        printLogo();

        // Keep showing the main menu until the customer checks out or exits.
        while (running) {
            displayMainMenu();

            int choice = InputHelper.getInt(scanner);

            switch (choice) {
                case 1:
                    PizzaMenu.addPizza(scanner, order);
                    break;
                case 2:
                    OrderMenu.addDrink(scanner, order);
                    break;
                case 3:
                    OrderMenu.addGarlicKnots(scanner, order);
                    break;
                case 4:
                    OrderMenu.displayOrder(order);
                    break;
                case 5:
                    if (order.isValid()) {
                        OrderMenu.displayOrder(order);

                        // Save the receipt only after the order passes validation.
                        try {
                            Receipt receipt = new Receipt();
                            receipt.saveReceipt(order);

                            System.out.println(BOLD + GREEN
                                    + "Thank you for ordering!" + RESET);

                            running = false;

                        } catch (Exception e) {
                            System.out.println(RED + "Could not save receipt: "
                                    + e.getMessage() + RESET);
                        }

                    } else {
                        System.out.println(RED
                                + "You must order a pizza, drink, or garlic knots."
                                + RESET);
                    }
                    break;
                case 6:
                    PizzaMenu.addSignaturePizza(scanner, order);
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

    /** Prints the application's main menu. */
    private static void displayMainMenu() {
        System.out.println(BOLD + CYAN + "\nMAIN MENU" + RESET);
        System.out.println(GREEN + "1. Add Pizza" + RESET);
        System.out.println(GREEN + "2. Add Drink" + RESET);
        System.out.println(GREEN + "3. Add Garlic Knots" + RESET);
        System.out.println(YELLOW + "4. View Order" + RESET);
        System.out.println(YELLOW + "5. Checkout" + RESET);
        System.out.println(PURPLE + "6. Signature Pizzas" + RESET);
        System.out.println(RED + "0. Exit" + RESET);
        System.out.print(BOLD + WHITE + "\nChoose an option: " + RESET);
    }

    /** Displays the original PIZZA-licious ASCII logo. */
    private static void printLogo() {
        System.out.println("\u001B[0;37m   \u001B[0;33m▄\u001B[0;93m▄\u001B[0;33m▄\u001B[0;37m       \u001B[0;97m▄\u001B[0;93;43m▓\u001B[0;33m▄\u001B[0;37m      \u001B[0;33m▄\u001B[0;93m▄\u001B[0;33m▄\u001B[0;37m        \u001B[0;33m▄\u001B[0;93m▄\u001B[0;33m▄\u001B[0;37m         \u001B[0;33m▄\u001B[0;93m▄\u001B[0;33m▄\u001B[0;37m       \u001B[0;33m▄\u001B[0;37m        \u001B[0;97m▄\u001B[0;93;43m▓\u001B[0;33m▄\u001B[0;37m   \u001B[0;33m▄\u001B[0;37m   \u001B[0;33m▄\u001B[0;93m▄\u001B[0;33m▄\u001B[0;37m     \u001B[0;97m▄\u001B[0;93;43m▓\u001B[0;33m▄\u001B[0;37m       \u001B[0;33m▄\u001B[0;93m▄\u001B[0;33m▄\u001B[0;37m           \u001B[0;33m▄▄\u001B[0;37m             \u001B[0;33m▄\u001B[0;93m▄\u001B[0;33m▄\u001B[0;37m    \u001B[0m\n" +
                "\u001B[0;37m \u001B[0;33m▄\u001B[0;93;43m▄\u001B[0;97m█\u001B[0;93;43m▀\u001B[0;93m▀\u001B[0;33m▀▄\u001B[0;37m      \u001B[0;33m▀\u001B[0;37m     \u001B[0;33m▄▀\u001B[0;93m▀\u001B[0;93;43m▀\u001B[0;97m█\u001B[0;93;43m▄\u001B[0;33m▄\u001B[0;37m    \u001B[0;33m▄▀\u001B[0;93m▀\u001B[0;93;43m▀\u001B[0;97m█\u001B[0;93;43m▄\u001B[0;33m▄\u001B[0;37m     \u001B[0;33m▄▀\u001B[0;93m▀\u001B[0;93;43m▀\u001B[0;97m█\u001B[0;93;43m▄\u001B[0;33m▄\u001B[0;37m    \u001B[0;33m▓\u001B[0;93;43m▄\u001B[0;33m▄\u001B[0;37m        \u001B[0;33m▀\u001B[0;37m    \u001B[0;93m▐\u001B[0;93;43m▄\u001B[0;33m■▀\u001B[0;93m▀\u001B[0;93;43m▀\u001B[0;93m█\u001B[0;93;43m▄\u001B[0;33m▄\u001B[0;37m    \u001B[0;33m▀\u001B[0;37m      \u001B[0;33m▄▀\u001B[0;93m▀\u001B[0;93;43m▀\u001B[0;97m█\u001B[0;93;43m▄\u001B[0;33m▄\u001B[0;37m        \u001B[0;33m▀\u001B[0;93;43m▀\u001B[0;97m█\u001B[0;93;43m▄\u001B[0;33m▄\u001B[0;37m         \u001B[0;33m▄\u001B[0;93;43m▒\u001B[0;93m▀\u001B[0;93;43m▀\u001B[0;97m█\u001B[0;93;43m▄\u001B[0;33m▄▄\u001B[0;37m \u001B[0m\n" +
                "\u001B[0;33m▀\u001B[0;93;43m▀\u001B[0;93m█\u001B[0;93;43m▌\u001B[0;37m   \u001B[0;33m▐\u001B[0;93;43m▄\u001B[0;33m▄\u001B[0;37m   \u001B[0;97m█\u001B[0;93;43m▌\u001B[0;33m▀\u001B[0;37m   \u001B[0;33m▀\u001B[0;37m    \u001B[0;93;43m▐▓▀\u001B[0;33m▀\u001B[0;37m  \u001B[0;33m▀\u001B[0;37m    \u001B[0;93;43m▐▓▀\u001B[0;33m▀\u001B[0;37m  \u001B[0;33m▄\u001B[0;93;43m▄\u001B[0;33m▌\u001B[0;37m   \u001B[0;93;43m▐\u001B[0;93m█\u001B[0;93;43m▀\u001B[0;33m▀\u001B[0;37m    \u001B[0;93;43m▀\u001B[0;97m█\u001B[0;93;43m▄\u001B[0;33m▄\u001B[0;37m     \u001B[0;97m█\u001B[0;93;43m▌\u001B[0;33m▀\u001B[0;37m   \u001B[0;93m██\u001B[0;37m    \u001B[0;93;43m▐\u001B[0;97m█\u001B[0;93;43m▀\u001B[0;33m▀\u001B[0;37m  \u001B[0;97m█\u001B[0;93;43m▌\u001B[0;33m▀\u001B[0;37m   \u001B[0;33m▄\u001B[0;93;43m▄\u001B[0;33m▌\u001B[0;37m   \u001B[0;93;43m▐\u001B[0;93m█\u001B[0;93;43m▀\u001B[0;33m▀\u001B[0;37m  \u001B[0;33m▄\u001B[0;93;43m▄\u001B[0;33m▄\u001B[0;37m    \u001B[0;93;43m▐\u001B[0;93m█\u001B[0;93;43m▀\u001B[0;33m▀\u001B[0;37m      \u001B[0;33m▄\u001B[0;93;43m▄\u001B[0;93m█▌\u001B[0;37m  \u001B[0;93;43m▐\u001B[0;93m█\u001B[0;93;43m▀\u001B[0;33m▀█\u001B[0m\n" +
                "\u001B[0;37m \u001B[0;33m▐\u001B[0;93;43m▓▓\u001B[0;37m    \u001B[0;93;43m▓█\u001B[0;37m  \u001B[0;33m▐\u001B[0;93m██\u001B[0;37m       \u001B[0;33m▄\u001B[0;93;43m▄▀\u001B[0;33m▀\u001B[0;37m       \u001B[0;33m▄\u001B[0;93;43m▄▀\u001B[0;33m▀\u001B[0;37m    \u001B[0;93;43m█▓\u001B[0;37m    \u001B[0;93;43m▓▓\u001B[0;33m▌\u001B[0;37m      \u001B[0;93;43m▐\u001B[0;93m█\u001B[0;93;43m▀\u001B[0;33m▀\u001B[0;37m   \u001B[0;33m▐\u001B[0;93m██\u001B[0;37m   \u001B[0;33m▐\u001B[0;93;43m██\u001B[0;37m    \u001B[0;33m▀\u001B[0;37m    \u001B[0;33m▐\u001B[0;93m██\u001B[0;37m    \u001B[0;93;43m█▓\u001B[0;37m    \u001B[0;93;43m▓▓\u001B[0;33m▌\u001B[0;37m   \u001B[0;93;43m█▓\u001B[0;33m▌\u001B[0;37m    \u001B[0;93;43m▓▓\u001B[0;33m▌\u001B[0;37m      \u001B[0;33m▐\u001B[0;97m█\u001B[0;93m██\u001B[0;37m  \u001B[0;33m▐\u001B[0;93;43m▓▓\u001B[0;33m█▀\u001B[0;37m \u001B[0m\n" +
                "\u001B[0;37m \u001B[0;33m░\u001B[0;93m█▒\u001B[0;33m▌\u001B[0;37m  \u001B[0;33m▐\u001B[0;93;43m█▀\u001B[0;33m▀\u001B[0;37m \u001B[0;33m▐\u001B[0;93;43m▐▓\u001B[0;93m▌\u001B[0;37m    \u001B[0;33m▄\u001B[0;93;43m▄▀\u001B[0;33m▀\u001B[0;37m       \u001B[0;33m▄\u001B[0;93;43m▄▀\u001B[0;33m▀\u001B[0;37m     \u001B[0;33m▐\u001B[0;93;43m█▓\u001B[0;37m   \u001B[0;93m▐\u001B[0;93;43m▓█\u001B[0;37m       \u001B[0;93;43m▓▓\u001B[0;33m▌\u001B[0;37m    \u001B[0;33m▐\u001B[0;93;43m▐▓\u001B[0;93m▌\u001B[0;37m  \u001B[0;33m▐\u001B[0;93;43m▐▓\u001B[0;93m▌\u001B[0;37m    \u001B[0;33m▄\u001B[0;37m   \u001B[0;33m▐\u001B[0;93;43m▐▓\u001B[0;93m▌\u001B[0;37m  \u001B[0;33m▐\u001B[0;93;43m█▓\u001B[0;37m   \u001B[0;93m▐\u001B[0;93;43m▓█\u001B[0;37m   \u001B[0;33m▐\u001B[0;93;43m█▓\u001B[0;37m    \u001B[0;93m▐\u001B[0;93;43m▓█\u001B[0;37m      \u001B[0;33m▄\u001B[0;37m  \u001B[0;93;43m▀\u001B[0;93m██\u001B[0;93;43m▄\u001B[0;33m▄\u001B[0;37m     \u001B[0m\n" +
                "\u001B[0;37m  \u001B[0;93m█▓\u001B[0;33m▀▄▄\u001B[0;93;43m░\u001B[0;33m▀\u001B[0;37m   \u001B[0;93;43m░■\u001B[0;93m█\u001B[0;93;43m▓\u001B[0;37m  \u001B[0;33m▄\u001B[0;93;43m▄▓▌\u001B[0;37m       \u001B[0;33m▄\u001B[0;93;43m▄▓▌\u001B[0;37m       \u001B[0;33m▀\u001B[0;93;43m▀█\u001B[0;33m▌\u001B[0;37m  \u001B[0;33m▐\u001B[0;93;43m▀\u001B[0;93m█\u001B[0;33m░▄\u001B[0;93m▄\u001B[0;33m▄\u001B[0;37m  \u001B[0;93m▐\u001B[0;93;43m▓█\u001B[0;37m     \u001B[0;93;43m░■\u001B[0;93m█\u001B[0;93;43m▓\u001B[0;37m   \u001B[0;33m▀\u001B[0;93;43m▀█\u001B[0;33m▌\u001B[0;37m  \u001B[0;33m▐▌\u001B[0;37m   \u001B[0;93;43m░■\u001B[0;93m█\u001B[0;93;43m▓\u001B[0;37m  \u001B[0;33m▀\u001B[0;93;43m▀█\u001B[0;33m▌\u001B[0;37m  \u001B[0;33m▐\u001B[0;93;43m▀\u001B[0;33m▀\u001B[0;37m   \u001B[0;33m▀\u001B[0;93;43m▀█\u001B[0;33m▌\u001B[0;37m   \u001B[0;33m▐\u001B[0;93;43m▀\u001B[0;93m█\u001B[0;33m░▄\u001B[0;93m▄\u001B[0;33m▄\u001B[0;37m \u001B[0;93;43m▄▓▌\u001B[0;37m  \u001B[0;33m▐\u001B[0;93m██\u001B[0;93;43m▓\u001B[0;33m▌\u001B[0;37m    \u001B[0m\n" +
                "\u001B[0;37m \u001B[0;33m▐\u001B[0;93;43m▓▓\u001B[0;37m         \u001B[0;33m▀▀\u001B[0;93;43m▀▀\u001B[0;37m  \u001B[0;33m▀\u001B[0;93;43m▀▓\u001B[0;33m▄\u001B[0;37m \u001B[0;33m▄▀\u001B[0;37m    \u001B[0;33m▀\u001B[0;93;43m▀▓\u001B[0;33m▄\u001B[0;37m \u001B[0;33m▄▀\u001B[0;37m     \u001B[0;33m▀\u001B[0;93;43m░\u001B[0;33m▄▄▀\u001B[0;37m \u001B[0;33m▀\u001B[0;93;43m▀▀\u001B[0;33m▀\u001B[0;37m   \u001B[0;33m▐\u001B[0;93;43m▀\u001B[0;93m█\u001B[0;33m░▄\u001B[0;93m▄\u001B[0;33m▄\u001B[0;37m  \u001B[0;33m▀▀\u001B[0;93;43m▀▀\u001B[0;37m    \u001B[0;33m▀\u001B[0;93;43m░\u001B[0;33m▄▄▀\u001B[0;37m     \u001B[0;33m▀▀\u001B[0;93;43m▀▀\u001B[0;37m   \u001B[0;33m▀\u001B[0;93;43m░\u001B[0;33m▄▄▀\u001B[0;37m       \u001B[0;33m▀\u001B[0;93;43m░\u001B[0;33m▄\u001B[0;37m \u001B[0;33m▄█▀▀\u001B[0;93;43m▀▀\u001B[0;33m▀\u001B[0;37m  \u001B[0;93;43m▓█\u001B[0;33m▌\u001B[0;37m  \u001B[0;33m▄\u001B[0;97m█\u001B[0;93;43m█\u001B[0;97m█\u001B[0;33m█\u001B[0;37m    \u001B[0m\n" +
                "\u001B[0;37m \u001B[0;33m▐\u001B[0;93;43m▐▓\u001B[0;93m▌\u001B[0;37m                \u001B[0;33m▀\u001B[0;93m▀\u001B[0;33m▀\u001B[0;37m        \u001B[0;33m▀\u001B[0;93m▀\u001B[0;33m▀\u001B[0;37m                      \u001B[0;33m▀\u001B[0;93;43m▀▀\u001B[0;33m▀\u001B[0;37m                                          \u001B[0;33m▀▀▀\u001B[0;37m        \u001B[0;93;43m▀\u001B[0;93m█\u001B[0;93;43m▄\u001B[0;33m▄\u001B[0;93;43m▄\u001B[0;93m███\u001B[0;33m▀\u001B[0;37m     \u001B[0m\n" +
                "\u001B[0;37m \u001B[0;93;43m░■\u001B[0;93m█\u001B[0;93;43m▓░\u001B[0;37m                                                                                                             \u001B[0;33m▀\u001B[0;93;43m▀▀░▀▀\u001B[0;33m▀\u001B[0;37m      \u001B[0m\n" +
                "\u001B[0;37m  \u001B[0;33m▀▀\u001B[0;93;43m▀\u001B[0;33m▀\u001B[0;37m                                                                                                                          \u001B[0m");
    }
}