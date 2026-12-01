
package com.pluralsight.models;

import com.pluralsight.interfaces.MenuItem;
import java.math.BigDecimal;

public class GarlicKnots implements MenuItem {

    private int quantity;
    private BigDecimal pricePerOrder;

    public GarlicKnots(int quantity, BigDecimal pricePerOrder) {
        this.quantity = quantity;
        this.pricePerOrder = pricePerOrder;
    }

    @Override
    public BigDecimal getPrice() {
        return pricePerOrder.multiply(
                BigDecimal.valueOf(quantity)
        );
    }

    @Override
    public String getDescription() {
        return quantity + " order(s) of Garlic Knots";
    }
}
