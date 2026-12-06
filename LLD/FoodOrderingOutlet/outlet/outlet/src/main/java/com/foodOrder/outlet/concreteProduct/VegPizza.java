package com.foodOrder.outlet.concreteProduct;

import org.springframework.stereotype.Component;

import com.foodOrder.outlet.baseProduct.BasePizza;
import com.foodOrder.outlet.enums.PizzaType;

@Component("VEG")
public class VegPizza implements BasePizza {

    @Override
    public String getDescription() {
        return "Veg Pizza";
    }

    @Override
    public double getPrice() {
        return 100;
    }

    @Override
    public PizzaType getPizzaType() {
        return PizzaType.VEG;
    }

}
