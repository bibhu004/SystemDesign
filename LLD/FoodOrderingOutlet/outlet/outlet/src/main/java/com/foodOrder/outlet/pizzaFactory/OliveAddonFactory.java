package com.foodOrder.outlet.pizzaFactory;

import org.springframework.stereotype.Component;

import com.foodOrder.outlet.baseProduct.BasePizza;
import com.foodOrder.outlet.decorators.OlivesDecorator;

@Component
public class OliveAddonFactory implements PizzaAddonFactory {

    @Override
    public String getName() {
        return "OLIVE";
    }

    @Override
    public boolean supports(BasePizza pizza) {
        return true;
    }

    @Override
    public BasePizza getBasePizza(BasePizza basePizza) {
        return new OlivesDecorator(basePizza);
    }

}
