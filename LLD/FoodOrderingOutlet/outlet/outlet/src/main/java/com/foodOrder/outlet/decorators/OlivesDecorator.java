package com.foodOrder.outlet.decorators;

import com.foodOrder.outlet.abstractDecorator.Decorator;
import com.foodOrder.outlet.baseProduct.BasePizza;

public class OlivesDecorator extends Decorator {

    public OlivesDecorator(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return super.basePizza.getDescription() + " , Olives";
    }

    @Override
    public double getPrice() {
        return basePizza.getPrice() + 30;
    }
}