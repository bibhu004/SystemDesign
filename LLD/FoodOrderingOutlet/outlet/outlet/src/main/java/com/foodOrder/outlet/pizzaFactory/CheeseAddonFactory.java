package com.foodOrder.outlet.pizzaFactory;

import org.springframework.stereotype.Component;

import com.foodOrder.outlet.baseProduct.BasePizza;
import com.foodOrder.outlet.decorators.CheeseDecorator;

@Component
public class CheeseAddonFactory implements PizzaAddonFactory {

    @Override
    public String getName() {
        return "CHEESE";
    }

    @Override
    public boolean supports(BasePizza pizza) {
        return true;
    }

    @Override
    public BasePizza getBasePizza(BasePizza basePizza) {
        return new CheeseDecorator(basePizza);
    }

}
