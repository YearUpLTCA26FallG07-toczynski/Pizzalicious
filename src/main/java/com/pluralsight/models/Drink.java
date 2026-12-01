
package com.pluralsight.models;

import com.pluralsight.interfaces.MenuItem;
import java.math.BigDecimal;

public class Drink implements MenuItem {

    private String name;
    private String size;
    private BigDecimal price;

    public Drink(String name, String size, BigDecimal price) {
        this.name = name;
        this.size = size;
        this.price = price;
    }

    @Override
    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public String getDescription() {
        return size + " " + name;
    }
}
