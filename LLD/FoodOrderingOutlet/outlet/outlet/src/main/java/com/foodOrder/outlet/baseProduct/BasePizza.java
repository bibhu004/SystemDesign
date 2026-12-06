package com.foodOrder.outlet.baseProduct;

import org.springframework.stereotype.Component;

import com.foodOrder.outlet.enums.PizzaType;

@Component
public interface BasePizza {

    String getDescription();

    double getPrice();

    PizzaType getPizzaType();
}
