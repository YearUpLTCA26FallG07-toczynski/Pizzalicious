package com.pluralsight.Models;

import com.pluralsight.Interfaces.MenuItem;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * A pizza with a size, crust, toppings, and an optional stuffed crust.
 * Signature pizzas (Margherita, Veggie) extend this class.
 */
public class Pizza implements MenuItem {

    private final String size;
    private final String crust;
    private final BigDecimal basePrice;
    private final BigDecimal stuffedCrustPrice;
    private final List<Topping> toppings = new ArrayList<>();
    private boolean stuffedCrust;

    public Pizza(String size, String crust,
                 BigDecimal basePrice, BigDecimal stuffedCrustPrice) {
        this.size = size;
        this.crust = crust;
        this.basePrice = basePrice;
        this.stuffedCrustPrice = stuffedCrustPrice;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public void removeTopping(Topping topping) {
        toppings.remove(topping);
    }

    /** Returns a copy, so callers change toppings through add/removeTopping. */
    public List<Topping> getToppings() {
        return new ArrayList<>(toppings);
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
        sb.append(size).append(" Pizza, ").append(crust).append(" crust");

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
