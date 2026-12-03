
package com.pluralsight.Specials;

import com.pluralsight.Menus.PizzaMenu;
import com.pluralsight.Models.Topping;

import java.math.BigDecimal;

public class MargheritaPizza extends PizzaMenu {

    public MargheritaPizza() {

        super(
                "Medium",
                "Regular",
                new BigDecimal("12.00"),
                new BigDecimal("2.00")
        );

        addTopping(new Topping(
                "Mozzarella", "PREMIUM",
                new BigDecimal("1.00")));

        addTopping(new Topping(
                "Tomatoes", "REGULAR",
                BigDecimal.ZERO));

        addTopping(new Topping(
                "Basil", "REGULAR",
                BigDecimal.ZERO));

        addTopping(new Topping(
                "Marinara", "REGULAR",
                BigDecimal.ZERO));

        addTopping(new Topping(
                "Olive Oil", "REGULAR",
                BigDecimal.ZERO));
    }
}
