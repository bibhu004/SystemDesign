package com.foodOrder.outlet.pizzaFactory;

import com.foodOrder.outlet.baseProduct.BasePizza;

public interface PizzaAddonFactory {

    String getName();

    boolean supports(BasePizza pizza);

    BasePizza getBasePizza(BasePizza basePizza);

}
