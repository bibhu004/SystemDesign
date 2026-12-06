package com.foodOrder.outlet.registry;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.foodOrder.outlet.baseProduct.BasePizza;

@Component
public class PizzaRegistry {

    private final Map<String, BasePizza> pizzaRegistry;

    public PizzaRegistry(Map<String, BasePizza> pizzas) {
        this.pizzaRegistry = pizzas;
    }

    public BasePizza getPizzaS(String name) {
        BasePizza pizza = pizzaRegistry.get(name.toUpperCase());

        if (pizza == null) {
            throw new IllegalArgumentException(
                    "Unknown pizza: " + name);
        }

        return pizza;
    }
}