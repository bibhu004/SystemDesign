package com.foodOrder.outlet.abstractDecorator;

import org.springframework.stereotype.Component;

import com.foodOrder.outlet.baseProduct.BasePizza;
import com.foodOrder.outlet.enums.PizzaType;

@Component
public abstract class Decorator implements BasePizza {

    protected BasePizza basePizza;

    protected Decorator(BasePizza basePizza) {
        this.basePizza = basePizza;
    }

    @Override
    public PizzaType getPizzaType() {
        return basePizza.getPizzaType();
    }

}
