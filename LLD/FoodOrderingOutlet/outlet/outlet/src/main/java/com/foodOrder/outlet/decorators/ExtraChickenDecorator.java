package com.foodOrder.outlet.decorators;

import com.foodOrder.outlet.abstractDecorator.Decorator;
import com.foodOrder.outlet.baseProduct.BasePizza;

public class ExtraChickenDecorator extends Decorator {

    public ExtraChickenDecorator(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public String getDescription() {
        return super.basePizza.getDescription() + " , Cheese";
    }

    @Override
    public double getPrice() {
        return basePizza.getPrice() + 120;
    }
}
