package com.pluralsight.models;

import com.pluralsight.interfaces.MenuItem;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pizza implements MenuItem {

    private String size;
    private String crust;
    private List<Topping> toppings;
    private boolean stuffedCrust;

    private BigDecimal basePrice;
    private BigDecimal stuffedCrustPrice;

    public Pizza(String size, String crust,
                 BigDecimal basePrice, BigDecimal stuffedCrustPrice) {

        this.size = size;
        this.crust = crust;
        this.basePrice = basePrice;
        this.stuffedCrustPrice = stuffedCrustPrice;

        this.toppings = new ArrayList<>();
        this.stuffedCrust = false;
    }

    public void addTopping(Topping topping) {
        toppings.add(topping);
    }

    public void removeTopping(Topping topping) {
        toppings.remove(topping);
    }

    public void setStuffedCrust(boolean stuffedCrust) {
        this.stuffedCrust = stuffedCrust;
    }

    public String getSize() {
        return size;
    }

    public String getCrust() {
        return crust;
    }

    public List<Topping> getToppings() {
        return toppings;
    }

    public boolean hasStuffedCrust() {
        return stuffedCrust;
    }

    @Override
    public BigDecimal getPrice() {

        BigDecimal total = basePrice;

        for (Topping topping : toppings) {

            if (topping.getCategory().equalsIgnoreCase("PREMIUM")) {
                total = total.add(topping.getPrice());
            }
        }

        if (stuffedCrust) {
            total = total.add(stuffedCrustPrice);
        }

        return total;
    }

    @Override
    public String getDescription() {

        return size + " Pizza, " + crust + " crust"
                + (stuffedCrust ? ", Stuffed Crust" : "")
                + ", Toppings: " + toppings;
    }
}