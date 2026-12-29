package com.tap.model;

import java.math.BigDecimal;
import java.util.Map;
import java.util.HashMap;
import java.util.Collection;
import java.util.Collections;

public class Cart {

    private Map<Integer, CartItem> items;

    // Constructor
    public Cart() {
        items = new HashMap<>();
    }

    // 1. Add item to cart
    public void addItem(Menu menu, int quantity) {

        if (menu == null || quantity <= 0) {
            throw new IllegalArgumentException(
                "Invalid menu or quantity"
            );
        }

        int menuId = menu.getMenuId();

        if (items.containsKey(menuId)) {

            CartItem existingItem = items.get(menuId);

            existingItem.setQuantity(
                existingItem.getQuantity() + quantity
            );

        } else {

            CartItem newItem = new CartItem(menu, quantity);

            items.put(menuId, newItem);
        }
    }

    // 2. Update item quantity
    public void updateItem(int menuId, int quantity) {

        if (quantity < 0) {
            throw new IllegalArgumentException(
                "Quantity cannot be negative"
            );
        }

        if (!items.containsKey(menuId)) {
            throw new IllegalArgumentException(
                "Item not found in cart"
            );
        }

        if (quantity == 0) {

            items.remove(menuId);

        } else {

            CartItem item = items.get(menuId);

            item.setQuantity(quantity);
        }
    }

    // 3. Remove item from cart
    public void removeItem(int menuId) {

        items.remove(menuId);
    }

    // 4. Retrieve all cart items
    public Collection<CartItem> getItems() {

        return Collections.unmodifiableCollection(
            items.values()
        );
    }

    // 5. Calculate total cart amount
    public BigDecimal getTotalAmount() {

        BigDecimal total = BigDecimal.ZERO;

        for (CartItem item : items.values()) {

            total = total.add(item.getItemTotal());
        }

        return total;
    }

    // 6. Clear all cart items
    public void clear() {

        items.clear();
    }
}
