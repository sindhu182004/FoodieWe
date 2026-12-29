package com.tap.test;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.tap.model.Restaurant;
import com.tap.model.User;
import com.tap.model.Menu;
import com.tap.model.Order;
import com.tap.model.OrderItem;
import com.tap.model.CartItem;
import com.tap.model.Cart;

public class ModelTest {

    public static void main(String[] args) {

        // 1. Test Restaurant
        Restaurant restaurant = new Restaurant(
            1, "Udupi Kitchen", "South Indian",
            20, "BTM Layout", 4.5,
            true, "images/udupi.jpg"
        );

        System.out.println("RESTAURANT TEST");
        System.out.println(restaurant);


        // 2. Test User
        User user = new User(
            1, "Ananya", "DEMO_ONLY",
            "ananya@example.com",
            "BTM Layout", "Customer",
            LocalDateTime.now(), null
        );

        System.out.println("\nUSER TEST");
        System.out.println(user);


        // 3. Test Menu
        Menu dosa = new Menu(
            1, 1, "Masala Dosa",
            "Crispy dosa with potato filling",
            new BigDecimal("80.00"),
            true, "images/dosa.jpg"
        );

        Menu meals = new Menu(
            2, 1, "Andhra Meals",
            "Traditional Andhra meals",
            new BigDecimal("150.00"),
            true, "images/meals.jpg"
        );

        System.out.println("\nMENU TEST");
        System.out.println(dosa);
        System.out.println(meals);


        // 4. Test Order
        Order order = new Order(
            1, 1, 1, LocalDateTime.now(),
            new BigDecimal("310.00"),
            "Delivered", "UPI"
        );

        System.out.println("\nORDER TEST");
        System.out.println(order);


        // 5. Test OrderItem
        OrderItem orderItem = new OrderItem(
            1, 1, 1, 2,
            new BigDecimal("160.00")
        );

        System.out.println("\nORDER ITEM TEST");
        System.out.println(orderItem);


        // 6. Test CartItem
        CartItem cartItem = new CartItem(dosa, 2);

        System.out.println("\nCART ITEM TEST");
        System.out.println(cartItem);
        System.out.println(
            "Item total: " + cartItem.getItemTotal()
        );


        // 7. Test Cart
        Cart cart = new Cart();

        System.out.println("\nCART TEST");

        cart.addItem(dosa, 2);
        cart.addItem(meals, 1);

        System.out.println(
            "Initial total: " + cart.getTotalAmount()
        );

        cart.addItem(dosa, 3);

        System.out.println(
            "After adding 3 dosas: "
            + cart.getTotalAmount()
        );

        cart.updateItem(1, 2);

        System.out.println(
            "After updating dosa quantity: "
            + cart.getTotalAmount()
        );

        System.out.println("\nAll cart items:");

        for (CartItem item : cart.getItems()) {

            System.out.println(
                item.getMenu().getItemName()
                + " | Quantity: " + item.getQuantity()
                + " | Total: " + item.getItemTotal()
            );
        }

        cart.removeItem(2);

        System.out.println(
            "After removing meals: "
            + cart.getTotalAmount()
        );

        cart.clear();

        System.out.println(
            "Final cart size: " + cart.getItems().size()
        );

        System.out.println(
            "Final total: " + cart.getTotalAmount()
        );
    }
}