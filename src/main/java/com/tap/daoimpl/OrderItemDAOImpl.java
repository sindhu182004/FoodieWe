
package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderItemDAO;
import com.tap.model.OrderItem;
import com.tap.util.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO {

    // SQL Queries

    private static final String INSERT_ORDER_ITEM =
        "INSERT INTO OrderItem "
        + "(OrderID, MenuID, Quantity, ItemTotal) "
        + "VALUES (?, ?, ?, ?)";

    private static final String SELECT_ORDER_ITEM =
        "SELECT * FROM OrderItem WHERE OrderItemID = ?";

    private static final String UPDATE_ORDER_ITEM =
        "UPDATE OrderItem SET Quantity = ?, "
        + "ItemTotal = ? WHERE OrderItemID = ?";

    private static final String DELETE_ORDER_ITEM =
        "DELETE FROM OrderItem WHERE OrderItemID = ?";

    private static final String SELECT_ALL_ORDER_ITEMS =
        "SELECT * FROM OrderItem";

    private static final String SELECT_ITEMS_BY_ORDER =
        "SELECT * FROM OrderItem WHERE OrderID = ?";


    // 1. Add OrderItem

    @Override
    public void addOrderItem(OrderItem orderItem) {

        try (Connection con = DBConnection.getConnection();

             PreparedStatement pstmt =
                 con.prepareStatement(INSERT_ORDER_ITEM)) {

            pstmt.setInt(1, orderItem.getOrderId());

            pstmt.setInt(2, orderItem.getMenuId());

            setQuantityAndTotal(pstmt, orderItem, 3);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {

                System.out.println(
                    "Order item added successfully!"
                );
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Failed to add order item", e
            );
        }
    }


    // 2. Get OrderItem by ID

    @Override
    public OrderItem getOrderItem(int orderItemId) {

        OrderItem orderItem = null;

        try (Connection con = DBConnection.getConnection();

             PreparedStatement pstmt =
                 con.prepareStatement(SELECT_ORDER_ITEM)) {

            pstmt.setInt(1, orderItemId);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {

                    orderItem = mapOrderItem(rs);
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Failed to retrieve order item", e
            );
        }

        return orderItem;
    }


    // 3. Update OrderItem

    @Override
    public void updateOrderItem(OrderItem orderItem) {

        try (Connection con = DBConnection.getConnection();

             PreparedStatement pstmt =
                 con.prepareStatement(UPDATE_ORDER_ITEM)) {

            setQuantityAndTotal(pstmt, orderItem, 1);

            pstmt.setInt(3, orderItem.getOrderItemId());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {

                System.out.println(
                    "Order item updated successfully!"
                );

            } else {

                System.out.println("No rows affected!");
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Failed to update order item", e
            );
        }
    }


    // 4. Delete OrderItem

    @Override
    public void deleteOrderItem(int orderItemId) {

        try (Connection con = DBConnection.getConnection();

             PreparedStatement pstmt =
                 con.prepareStatement(DELETE_ORDER_ITEM)) {

            pstmt.setInt(1, orderItemId);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {

                System.out.println(
                    "Order item deleted successfully!"
                );

            } else {

                System.out.println("Order item not found!");
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Failed to delete order item", e
            );
        }
    }


    // 5. Get All OrderItems

    @Override
    public List<OrderItem> getAllOrderItems() {

        return fetchOrderItems(
            SELECT_ALL_ORDER_ITEMS, null
        );
    }


    // 6. Get OrderItems by OrderID

    @Override
    public List<OrderItem> getOrderItemsByOrder(
            int orderId) {

        return fetchOrderItems(
            SELECT_ITEMS_BY_ORDER, orderId
        );
    }


    // Helper Method 1:
    // Convert ResultSet row into OrderItem object

    private OrderItem mapOrderItem(ResultSet rs)
            throws SQLException {

        OrderItem orderItem = new OrderItem();

        orderItem.setOrderItemId(
            rs.getInt("OrderItemID")
        );

        orderItem.setOrderId(
            rs.getInt("OrderID")
        );

        orderItem.setMenuId(
            rs.getInt("MenuID")
        );

        orderItem.setQuantity(
            rs.getInt("Quantity")
        );

        orderItem.setItemTotal(
            rs.getBigDecimal("ItemTotal")
        );

        return orderItem;
    }


    // Helper Method 2:
    // Bind Quantity and ItemTotal parameters

    private void setQuantityAndTotal(
            PreparedStatement pstmt,
            OrderItem orderItem,
            int startIndex) throws SQLException {

        pstmt.setInt(
            startIndex,
            orderItem.getQuantity()
        );

        pstmt.setBigDecimal(
            startIndex + 1,
            orderItem.getItemTotal()
        );
    }


    // Helper Method 3:
    // Retrieve multiple OrderItems

    private List<OrderItem> fetchOrderItems(
            String query, Integer orderId) {

        List<OrderItem> orderItems = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();

             PreparedStatement pstmt =
                 con.prepareStatement(query)) {

            if (orderId != null) {

                pstmt.setInt(1, orderId);
            }

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    orderItems.add(mapOrderItem(rs));
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Failed to retrieve order items", e
            );
        }

        return orderItems;
    }
}
