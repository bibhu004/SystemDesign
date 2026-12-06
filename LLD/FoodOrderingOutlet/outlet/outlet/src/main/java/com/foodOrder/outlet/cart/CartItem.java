package com.foodOrder.outlet.cart;

import com.foodOrder.outlet.baseProduct.BasePizza;

public class CartItem {

    private final Long id;
    private BasePizza pizza;

    public CartItem(Long id, BasePizza pizza) {
        this.id = id;
        this.pizza = pizza;
    }

    public Long getId() {
        return id;
    }

    public BasePizza getPizza() {
        return pizza;
    }

    public void setPizza(BasePizza pizza) {
        this.pizza = pizza;
    }
}