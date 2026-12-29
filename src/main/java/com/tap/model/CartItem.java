package com.tap.model;

import java.math.BigDecimal;

public class CartItem {

    private Menu menu;
    private int quantity;

    // Zero-parameter constructor
    public CartItem() {
    }

    // Parameterized constructor
    public CartItem(Menu menu, int quantity) {
        this.menu = menu;
        this.quantity = quantity;
    }

    public Menu getMenu() {
        return menu;
    }

    public void setMenu(Menu menu) {
        this.menu = menu;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Calculate item total dynamically
    public BigDecimal getItemTotal() {
        return menu.getPrice().multiply(
            BigDecimal.valueOf(quantity)
        );
    }

    @Override
    public String toString() {
        return "CartItem [menu=" + menu
                + ", quantity=" + quantity + "]";
    }
}