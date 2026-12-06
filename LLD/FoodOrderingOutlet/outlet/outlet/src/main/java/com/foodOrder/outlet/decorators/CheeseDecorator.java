package com.foodOrder.outlet.decorators;

import com.foodOrder.outlet.abstractDecorator.Decorator;
import com.foodOrder.outlet.baseProduct.BasePizza;

public class CheeseDecorator extends Decorator {

    public CheeseDecorator(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return super.basePizza.getDescription() + " , Cheese";
    }

    @Override
    public double getPrice() {
        return basePizza.getPrice() + 20;
    }
}
