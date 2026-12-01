
package com.pluralsight.models;

import com.pluralsight.interfaces.MenuItem;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private List<MenuItem> items;

    public Order() {
        items = new ArrayList<>();
    }

    public void addItem(MenuItem item) {
        items.add(item);
    }

    public void removeItem(MenuItem item) {
        items.remove(item);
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

    public boolean isValid() {

        boolean hasPizza = false;
        boolean hasDrink = false;
        boolean hasKnots = false;

        for (MenuItem item : items) {

            if (item instanceof Pizza) {
                hasPizza = true;
            }

            if (item instanceof Drink) {
                hasDrink = true;
            }

            if (item instanceof GarlicKnots) {
                hasKnots = true;
            }
        }

        return hasPizza || hasDrink || hasKnots;
    }
}
