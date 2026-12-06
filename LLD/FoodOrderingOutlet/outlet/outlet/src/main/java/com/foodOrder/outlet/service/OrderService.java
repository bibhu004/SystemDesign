package com.foodOrder.outlet.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;

import com.foodOrder.outlet.baseProduct.BasePizza;
import com.foodOrder.outlet.cart.CartItem;
import com.foodOrder.outlet.registry.DecoratorRegistry;
import com.foodOrder.outlet.registry.PizzaRegistry;

@Service
public class OrderService {

    public long id = 1;

    private DecoratorRegistry decoratorRegistry;
    private PizzaRegistry pizzaRegistry;

    List<CartItem> items;

    public OrderService(DecoratorRegistry decoratorRegistry, PizzaRegistry pizzaRegistry) {
        this.decoratorRegistry = decoratorRegistry;
        this.pizzaRegistry = pizzaRegistry;
        items = new ArrayList<>();
    }

    public CartItem addBaseProduct(String name) {
        BasePizza pizza = pizzaRegistry.getPizzaS(name);
        CartItem cartItem = new CartItem(id++, pizza);
        items.add(cartItem);
        return cartItem;
    }

    public CartItem addAddOn(Long id, String addon) {
        CartItem itm = items.stream().filter(item -> item.getId().equals(id)).findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Cart Item not found " + id));

        BasePizza pizza = decoratorRegistry.getDecorator(addon, itm.getPizza());
        itm.setPizza(pizza);
        return itm;
    }

    public List<CartItem> getCart() {
        return Collections.unmodifiableList(items);
    }

}
