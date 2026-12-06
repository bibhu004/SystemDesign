package com.foodOrder.outlet.pizzaFactory;

import org.springframework.stereotype.Component;

import com.foodOrder.outlet.baseProduct.BasePizza;
import com.foodOrder.outlet.decorators.ExtraChickenDecorator;
import com.foodOrder.outlet.enums.PizzaType;

@Component
public class ExtraChickenAddonFactory
        implements PizzaAddonFactory {

    @Override
    public String getName() {
        return "EXTRA_CHICKEN";
    }

    @Override
    public boolean supports(BasePizza pizza) {
        return pizza.getPizzaType() == PizzaType.NON_VEG;
    }

    @Override
    public BasePizza getBasePizza(BasePizza pizza) {
        return new ExtraChickenDecorator(pizza);
    }
}
