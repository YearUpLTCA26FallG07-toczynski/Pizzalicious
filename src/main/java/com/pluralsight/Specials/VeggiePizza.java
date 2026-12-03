
package com.pluralsight.Specials;

import com.pluralsight.Menus.PizzaMenu;
import com.pluralsight.Models.Topping;

import java.math.BigDecimal;

public class VeggiePizza extends PizzaMenu {

    public VeggiePizza() {

        super(
                "Personal",
                "Regular",
                new BigDecimal("8.00"),
                new BigDecimal("2.00")
        );

        addTopping(new Topping(
                "Bell Peppers", "REGULAR",
                BigDecimal.ZERO));

        addTopping(new Topping(
                "Spinach", "REGULAR",
                BigDecimal.ZERO));

        addTopping(new Topping(
                "Olives", "REGULAR",
                BigDecimal.ZERO));

        addTopping(new Topping(
                "Onions", "REGULAR",
                BigDecimal.ZERO));

        addTopping(new Topping(
                "Marinara", "REGULAR",
                BigDecimal.ZERO));

        addTopping(new Topping(
                "Mozzarella", "PREMIUM",
                new BigDecimal("1.00")));
    }
}
