package com.equal.shopping_cart;

public class CartItem {
    private String productName;
    private int quantity;
    private double unitPrice;

    public CartItem(String productName, int quantity, double unitPrice) {
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    // Getter and Setter for quantity
    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Getter for productName
    public String getProductName() {
        return productName;
    }

    // Getter for unitPrice
    public double getUnitPrice() {
        return unitPrice;
    }

    // Calculate total price for this item
    public double getTotalPrice() {
        return unitPrice * quantity;
    }
}