package com.tap.dao;

import java.util.List;
import com.tap.model.Order;

public interface OrderDAO {

    // Place a new order and return generated OrderID
    int addOrder(Order order);

    // Retrieve a particular order
    Order getOrder(int orderId);

    // Update order details
    void updateOrder(Order order);

    // Delete an order
    void deleteOrder(int orderId);

    // Retrieve all orders
    List<Order> getAllOrders();

    // Retrieve customer's order history
    List<Order> getOrdersByUser(int userId);

    // Retrieve orders received by a restaurant
    List<Order> getOrdersByRestaurant(int restaurantId);

    // Update order status
    void updateOrderStatus(int orderId, String status);

}