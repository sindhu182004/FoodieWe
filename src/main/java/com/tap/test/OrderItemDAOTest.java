
package com.tap.test;

import java.math.BigDecimal;
import java.util.List;

import com.tap.dao.OrderDAO;
import com.tap.dao.OrderItemDAO;
import com.tap.daoimpl.OrderDAOImpl;
import com.tap.daoimpl.OrderItemDAOImpl;
import com.tap.model.Order;
import com.tap.model.OrderItem;

public class OrderItemDAOTest {

    public static void main(String[] args) {

        OrderDAO orderDAO = new OrderDAOImpl();

        OrderItemDAO itemDAO = new OrderItemDAOImpl();

        int orderId = 0;

        int initialOrderCount =
                orderDAO.getAllOrders().size();

        int initialItemCount =
                itemDAO.getAllOrderItems().size();

        try {

            // 1. Test getAllOrderItems()

            System.out.println(
                "\n--- Testing getAllOrderItems() ---"
            );

            List<OrderItem> allItems =
                    itemDAO.getAllOrderItems();

            System.out.println(
                "Total OrderItems: " + allItems.size()
            );

            for (OrderItem item : allItems) {

                System.out.println(item);
            }


            // 2. Test getOrderItem()

            System.out.println(
                "\n--- Testing getOrderItem() ---"
            );

            OrderItem existingItem =
                    itemDAO.getOrderItem(1);

            verify(existingItem != null,
                    "Existing item retrieved");

            System.out.println(existingItem);


            // 3. Test getOrderItemsByOrder()

            System.out.println(
                "\n--- Testing getOrderItemsByOrder() ---"
            );

            List<OrderItem> items =
                    itemDAO.getOrderItemsByOrder(1);

            System.out.println(
                "Items in Order 1: " + items.size()
            );

            for (OrderItem item : items) {

                verify(item.getOrderId() == 1,
                        "Correct OrderID");

                System.out.println(item);
            }

            verify(!items.isEmpty(),
                    "Order items retrieved");


            // Create a temporary parent Order

            System.out.println(
                "\n--- Creating Temporary Order ---"
            );

            Order order = new Order();

            order.setUserId(1);
            order.setRestaurantId(1);
            order.setTotalAmount(BigDecimal.valueOf(160));
            order.setStatus("Pending");
            order.setPaymentMethod("UPI");

            orderId = orderDAO.addOrder(order);

            System.out.println(
                "Temporary OrderID: " + orderId
            );


            // 4. Test addOrderItem()

            System.out.println(
                "\n--- Testing addOrderItem() ---"
            );

            OrderItem newItem = new OrderItem();

            newItem.setOrderId(orderId);
            newItem.setMenuId(1);
            newItem.setQuantity(2);
            newItem.setItemTotal(BigDecimal.valueOf(160));

            itemDAO.addOrderItem(newItem);

            List<OrderItem> savedItems =
                    itemDAO.getOrderItemsByOrder(orderId);

            verify(savedItems.size() == 1,
                    "Order item inserted");

            OrderItem savedItem = savedItems.get(0);

            int itemId = savedItem.getOrderItemId();

            verify(savedItem.getMenuId() == 1
                    && savedItem.getQuantity() == 2
                    && savedItem.getItemTotal().compareTo(
                        BigDecimal.valueOf(160)) == 0,
                    "Inserted values verified");

            System.out.println(
                "Generated OrderItemID: " + itemId
            );

            System.out.println(savedItem);


            // 5. Test updateOrderItem()

            System.out.println(
                "\n--- Testing updateOrderItem() ---"
            );

            savedItem.setQuantity(3);

            savedItem.setItemTotal(
                BigDecimal.valueOf(80).multiply(
                    BigDecimal.valueOf(3)
                )
            );

            itemDAO.updateOrderItem(savedItem);

            // Update the parent order total

            Order savedOrder = orderDAO.getOrder(orderId);

            savedOrder.setTotalAmount(
                savedItem.getItemTotal()
            );

            orderDAO.updateOrder(savedOrder);

            OrderItem updatedItem =
                    itemDAO.getOrderItem(itemId);

            verify(updatedItem != null
                    && updatedItem.getQuantity() == 3
                    && updatedItem.getItemTotal().compareTo(
                        BigDecimal.valueOf(240)) == 0,
                    "Updated values verified");

            System.out.println(updatedItem);


            // 6. Test deleteOrderItem()

            System.out.println(
                "\n--- Testing deleteOrderItem() ---"
            );

            itemDAO.deleteOrderItem(itemId);

            verify(itemDAO.getOrderItem(itemId) == null,
                    "Order item deletion verified");

            verify(itemDAO.getOrderItemsByOrder(
                    orderId).isEmpty(),
                    "Temporary order has no items");

            System.out.println(
                "\nAll six DAO method tests passed!"
            );

        } finally {

            // Cleanup temporary test records

            if (orderId > 0) {

                System.out.println(
                    "\n--- Cleaning Temporary Records ---"
                );

                List<OrderItem> remainingItems =
                    itemDAO.getOrderItemsByOrder(orderId);

                for (OrderItem item : remainingItems) {

                    itemDAO.deleteOrderItem(
                        item.getOrderItemId()
                    );
                }

                orderDAO.deleteOrder(orderId);
            }
        }

        // Verify original record counts

        int finalOrderCount =
                orderDAO.getAllOrders().size();

        int finalItemCount =
                itemDAO.getAllOrderItems().size();

        System.out.println(
            "\nFinal Total Orders: " + finalOrderCount
        );

        System.out.println(
            "Final Total OrderItems: " + finalItemCount
        );

        verify(initialOrderCount == finalOrderCount,
                "Original order count restored");

        verify(initialItemCount == finalItemCount,
                "Original order item count restored");

        System.out.println(
            "\nALL TESTS COMPLETED SUCCESSFULLY!"
        );
    }


    // Helper method to verify test results

    private static void verify(
            boolean condition, String message) {

        if (!condition) {

            throw new IllegalStateException(
                "FAIL: " + message
            );
        }

        System.out.println("PASS: " + message);
    }
}
