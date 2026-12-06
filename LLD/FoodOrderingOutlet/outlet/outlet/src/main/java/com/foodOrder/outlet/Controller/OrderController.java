package com.foodOrder.outlet.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.foodOrder.outlet.cart.CartItem;
import com.foodOrder.outlet.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Example: POST /api/add/item/VEG
    @PostMapping("/add/item/{pizza}")
    public ResponseEntity<CartItem> addItem(@PathVariable String pizza) {
        return ResponseEntity.ok(orderService.addBaseProduct(pizza));
    }

    // Example: POST /api/add/addon/MARGHERITA?addons=CHEESE,OLIVES
    @PostMapping("/add/addon/{id}")
    public ResponseEntity<CartItem> addAddons(
            @PathVariable Long id,
            @RequestParam List<String> addons) {

        CartItem item = null;

        for (String addon : addons) {
            item = orderService.addAddOn(id, addon);
        }

        return ResponseEntity.ok(item);
    }

    @GetMapping("/get/cart")
    public ResponseEntity<List<CartItem>> getCart() {
        return ResponseEntity.ok(orderService.getCart());
    }

}