package com.pluralsight.Models;

import com.pluralsight.Interfaces.MenuItem;
import java.math.BigDecimal;

public class Topping implements MenuItem {

    private String name;
    private String category;
    private BigDecimal price;

    public Topping(String name, String category, BigDecimal price) {
        this.name = name;
        this.category = category;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    @Override
    public BigDecimal getPrice() {
        return price;
    }

    @Override
    public String getDescription() {
        return name + " (" + category + ")";
    }
}