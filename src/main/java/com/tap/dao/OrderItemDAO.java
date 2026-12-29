package com.tap.dao;

import java.util.List;
import com.tap.model.OrderItem;

public interface OrderItemDAO {

    // Insert a new order item
    void addOrderItem(OrderItem orderItem);

    // Retrieve a particular order item
    OrderItem getOrderItem(int orderItemId);

    // Update an order item
    void updateOrderItem(OrderItem orderItem);

    // Delete an order item
    void deleteOrderItem(int orderItemId);

    // Retrieve all order items
    List<OrderItem> getAllOrderItems();

    // Retrieve all items belonging to a particular order
    List<OrderItem> getOrderItemsByOrder(int orderId);

}