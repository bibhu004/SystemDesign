package com.foodOrder.outlet.concreteProduct;

import org.springframework.stereotype.Component;

import com.foodOrder.outlet.baseProduct.BasePizza;
import com.foodOrder.outlet.enums.PizzaType;

@Component("CHICKEN")
public class ChickenPizza implements BasePizza {

    @Override
    public String getDescription() {
        return "Chicken Pizza";
    }

    @Override
    public double getPrice() {
        return 150;
    }

    @Override
    public PizzaType getPizzaType() {
        return PizzaType.NON_VEG;
    }

}
