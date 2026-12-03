
package com.pluralsight.Menus;

import com.pluralsight.Models.MenuItem;
import com.pluralsight.Models.Topping;
import com.pluralsight.Specials.MargheritaPizza;
import com.pluralsight.Specials.VeggiePizza;
import com.pluralsight.Utilities.InputHelper;

import java.math.BigDecimal;
import java.util.Scanner;

/**
 * Creates custom pizzas and signature pizzas.
 */
public class PizzaMenu implements MenuItem {

    private final String size;
    private final String crust;
    private final BigDecimal basePrice;
    private final BigDecimal stuffedCrustPrice;

    private final java.util.List<Topping> toppings =
            new java.util.ArrayList<>();

    private boolean stuffedCrust;

    public PizzaMenu(String size, String crust,
                     BigDecimal basePrice,
                     BigDecimal stuffedCrustPrice) {
        this.size = size;
        this.crust = crust;
        this.basePrice = basePrice;
        this.stuffedCrustPrice = stuffedCrustPrice;
    }

    /**
     * Starts the custom pizza ordering process.
     */
    public static void addPizza(Scanner scanner, OrderMenu order) {

        System.out.println("\n--- CREATE YOUR PIZZA ---");
        System.out.println("1. Personal - $8.00");
        System.out.println("2. Medium - $12.00");
        System.out.println("3. Large - $15.00");
        System.out.println("0. Cancel");

        System.out.print("Choose a size: ");
        int sizeChoice = InputHelper.getInt(scanner);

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
                price = new BigDecimal("15.00");
                break;
            case 0:
                return;
            default:
                System.out.println("Invalid size. Returning to main menu.");
                return;
        }

        System.out.println("\nChoose your crust:");
        System.out.println("1. Regular");
        System.out.println("2. Thin");

        System.out.print("Choose a crust: ");
        int crustChoice = InputHelper.getInt(scanner);

        String crust;

        if (crustChoice == 1) {
            crust = "Regular";
        } else if (crustChoice == 2) {
            crust = "Thin";
        } else {
            System.out.println("Invalid crust. Returning to main menu.");
            return;
        }

        PizzaMenu pizza = new PizzaMenu(
                size,
                crust,
                price,
                new BigDecimal("2.00")
        );

        System.out.println("\nAdd stuffed crust?");
        System.out.println("1. Yes - $2.00");
        System.out.println("2. No");

        System.out.print("Choose an option: ");
        int stuffedChoice = InputHelper.getInt(scanner);

        if (stuffedChoice == 1) {
            pizza.setStuffedCrust(true);
        } else if (stuffedChoice != 2) {
            System.out.println("Invalid option. Stuffed crust skipped.");
        }

        // Allow customers to add multiple toppings.
        boolean addingToppings = true;

        while (addingToppings) {

            System.out.println("\n--- TOPPINGS ---");
            System.out.println("1. Pepperoni - $1.00");
            System.out.println("2. Sausage - $1.00");
            System.out.println("3. Mushrooms - Free");
            System.out.println("4. Onions - Free");
            System.out.println("5. Green Peppers - Free");
            System.out.println("6. Mozzarella - $1.00");
            System.out.println("0. Finish toppings");

            System.out.print("Choose a topping: ");
            int toppingChoice = InputHelper.getInt(scanner);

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
                            "Green Peppers", "REGULAR",
                            BigDecimal.ZERO));
                    break;

                case 6:
                    pizza.addTopping(new Topping(
                            "Mozzarella", "PREMIUM",
                            new BigDecimal("1.00")));
                    break;

                case 0:
                    addingToppings = false;
                    break;

                default:
                    System.out.println("Invalid topping choice.");
            }
        }

        order.addItem(pizza);

        System.out.println("\nPizza successfully added!");
        System.out.println(pizza.getDescription());
        System.out.println("Pizza price: $" + pizza.getPrice());
    }

    /**
     * Displays the available signature pizzas.
     */
    public static void addSignaturePizza(
            Scanner scanner, OrderMenu order) {

        System.out.println("\n--- SIGNATURE PIZZAS ---");
        System.out.println("1. Margherita Pizza - $13.00 base");
        System.out.println("2. Veggie Pizza - $9.00 base");
        System.out.println("0. Return to main menu");

        System.out.print("Choose a pizza: ");
        int choice = InputHelper.getInt(scanner);

        switch (choice) {
            case 1:
                order.addItem(new MargheritaPizza());
                System.out.println("Margherita Pizza added!");
                break;

            case 2:
                order.addItem(new VeggiePizza());
                System.out.println("Veggie Pizza added!");
                break;

            case 0:
                return;

            default:
                System.out.println("Invalid option.");
        }
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public void removeTopping(Topping topping) {
        toppings.remove(topping);
    }

    public java.util.List<Topping> getToppings() {
        return new java.util.ArrayList<>(toppings);
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    public boolean hasStuffedCrust() {
        return stuffedCrust;
    }

    @Override
    public BigDecimal getPrice() {

        BigDecimal total = basePrice;

        if (stuffedCrust) {
            total = total.add(stuffedCrustPrice);
        }

        for (Topping topping : toppings) {
            total = total.add(topping.getPrice());
        }

        return total;
    }

    @Override
    public String getDescription() {

        StringBuilder sb = new StringBuilder();

        sb.append(size)
                .append(" Pizza, ")
                .append(crust)
                .append(" crust");

        if (stuffedCrust) {
            sb.append(", Stuffed Crust");
        }

        if (toppings.isEmpty()) {
            sb.append(", no toppings");
        } else {
            sb.append(", Toppings: ");

            for (int i = 0; i < toppings.size(); i++) {

                if (i > 0) {
                    sb.append(", ");
                }

                sb.append(toppings.get(i).getName());
            }
        }

        return sb.toString();
    }
}
