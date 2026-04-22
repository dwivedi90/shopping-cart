package com.equal.shopping_cart;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class CartService {
    private final PriceService priceService;
    private final Map<String, CartItem> cart = new HashMap<>();

    public CartService(PriceService priceService) {
        this.priceService = priceService;
    }

    public void addProduct(String productName, int quantity) {
        double price = priceService.getPrice(productName);
        CartItem item = cart.getOrDefault(productName, new CartItem(productName, 0, price));
        item.setQuantity(item.getQuantity() + quantity);
        cart.put(productName, item);
    }

    public Collection<CartItem> getItems() {
        return cart.values();
    }

    public double getSubtotal() {
        return cart.values().stream().mapToDouble(CartItem::getTotalPrice).sum();
    }

    public double getTax() {
        return round(getSubtotal() * 0.125);
    }

    public double getTotal() {
        return round(getSubtotal() + getTax());
    }

    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
