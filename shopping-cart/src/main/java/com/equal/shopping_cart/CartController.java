package com.equal.shopping_cart;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/cart")
public class CartController {
    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping("/add")
    public void addProduct(@RequestParam String product, @RequestParam int quantity) {
        cartService.addProduct(product, quantity);
    }

    @GetMapping("/state")
    public Map<String, Object> getCartState() {
        Map<String, Object> state = new HashMap<>();
        state.put("items", cartService.getItems());
        state.put("subtotal", cartService.getSubtotal());
        state.put("tax", cartService.getTax());
        state.put("total", cartService.getTotal());
        return state;
    }
}