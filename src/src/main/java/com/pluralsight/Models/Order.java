package com.pluralsight.Models;

import com.pluralsight.Interfaces.MenuItem;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Holds everything the customer has ordered (pizzas, drinks, garlic knots).
 */
public class Order {

    private final List<MenuItem> items = new ArrayList<>();

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public List<MenuItem> getItems() {
        return items;
    }

    public BigDecimal getTotalPrice() {
        BigDecimal total = BigDecimal.ZERO;
        for (MenuItem item : items) {
            total = total.add(item.getPrice());
        }
        return total;
    }

    /** An order is valid once it contains at least one item. */
    public boolean isValid() {
        return !items.isEmpty();
    }
}
