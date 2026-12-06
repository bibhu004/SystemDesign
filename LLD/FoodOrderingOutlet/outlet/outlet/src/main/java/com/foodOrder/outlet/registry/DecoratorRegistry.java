package com.foodOrder.outlet.registry;

import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Component;
import com.foodOrder.outlet.baseProduct.BasePizza;
import com.foodOrder.outlet.pizzaFactory.PizzaAddonFactory;

@Component
public class DecoratorRegistry {

    HashMap<String, PizzaAddonFactory> addOnRegistry;

    public DecoratorRegistry(List<PizzaAddonFactory> addonFactories) {
        this.addOnRegistry = new HashMap<>();
        for (PizzaAddonFactory addons : addonFactories) {
            addOnRegistry.put(addons.getName(), addons);
        }
    }

    public BasePizza getDecorator(String name, BasePizza pizza) {

        PizzaAddonFactory factory = addOnRegistry.get(name.toUpperCase());

        if (factory == null) {
            throw new IllegalArgumentException(
                    "Unknown add-on: " + name);
        }

        if (!factory.supports(pizza)) {
            throw new IllegalArgumentException(
                    name + " is not allowed for "
                            + pizza.getPizzaType() + " pizza");
        }

        return factory.getBasePizza(pizza);
    }
}
