
package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderDAO;
import com.tap.model.Order;
import com.tap.util.DBConnection;

public class OrderDAOImpl implements OrderDAO {

    // SQL Queries

    private static final String INSERT_ORDER =
        "INSERT INTO OrderTable "
        + "(UserID, RestaurantID, TotalAmount, "
        + "Status, PaymentMethod) "
        + "VALUES (?, ?, ?, ?, ?)";

    private static final String SELECT_ORDER =
        "SELECT * FROM OrderTable WHERE OrderID = ?";

    private static final String UPDATE_ORDER =
        "UPDATE OrderTable SET UserID = ?, "
        + "RestaurantID = ?, TotalAmount = ?, "
        + "Status = ?, PaymentMethod = ? "
        + "WHERE OrderID = ?";

    private static final String DELETE_ORDER =
        "DELETE FROM OrderTable WHERE OrderID = ?";

    private static final String SELECT_ALL_ORDERS =
        "SELECT * FROM OrderTable";

    private static final String SELECT_ORDERS_BY_USER =
        "SELECT * FROM OrderTable WHERE UserID = ?";

    private static final String SELECT_ORDERS_BY_RESTAURANT =
        "SELECT * FROM OrderTable WHERE RestaurantID = ?";

    private static final String UPDATE_ORDER_STATUS =
        "UPDATE OrderTable SET Status = ? "
        + "WHERE OrderID = ?";


    // 1. Add Order

    @Override
    public int addOrder(Order order) {

        try (Connection con = DBConnection.getConnection();

             PreparedStatement pstmt =
                 con.prepareStatement(
                     INSERT_ORDER,
                     Statement.RETURN_GENERATED_KEYS
                 )) {

            setOrderParameters(pstmt, order);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {

                try (ResultSet rs = pstmt.getGeneratedKeys()) {

                    if (rs.next()) {

                        int orderId = rs.getInt(1);

                        System.out.println(
                            "Order added successfully!"
                        );

                        return orderId;
                    }
                }
            }

            throw new SQLException(
                "Order insertion or key retrieval failed"
            );

        } catch (SQLException e) {

            throw new RuntimeException(
                "Failed to add order", e
            );
        }
    }


    // 2. Get Order by ID

    @Override
    public Order getOrder(int orderId) {

        Order order = null;

        try (Connection con = DBConnection.getConnection();

             PreparedStatement pstmt =
                 con.prepareStatement(SELECT_ORDER)) {

            pstmt.setInt(1, orderId);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {

                    order = mapOrder(rs);
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Failed to retrieve order", e
            );
        }

        return order;
    }


    // 3. Update Order

    @Override
    public void updateOrder(Order order) {

        try (Connection con = DBConnection.getConnection();

             PreparedStatement pstmt =
                 con.prepareStatement(UPDATE_ORDER)) {

            setOrderParameters(pstmt, order);

            pstmt.setInt(6, order.getOrderId());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {

                System.out.println(
                    "Order updated successfully!"
                );

            } else {

                System.out.println("No rows affected!");
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Failed to update order", e
            );
        }
    }


    // 4. Delete Order

    @Override
    public void deleteOrder(int orderId) {

        try (Connection con = DBConnection.getConnection();

             PreparedStatement pstmt =
                 con.prepareStatement(DELETE_ORDER)) {

            pstmt.setInt(1, orderId);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {

                System.out.println(
                    "Order deleted successfully!"
                );

            } else {

                System.out.println("Order not found!");
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Failed to delete order", e
            );
        }
    }


    // 5. Get All Orders

    @Override
    public List<Order> getAllOrders() {

        return fetchOrders(SELECT_ALL_ORDERS, null);
    }


    // 6. Get Orders by User

    @Override
    public List<Order> getOrdersByUser(int userId) {

        return fetchOrders(
            SELECT_ORDERS_BY_USER, userId
        );
    }


    // 7. Get Orders by Restaurant

    @Override
    public List<Order> getOrdersByRestaurant(
            int restaurantId) {

        return fetchOrders(
            SELECT_ORDERS_BY_RESTAURANT, restaurantId
        );
    }


    // 8. Update Order Status

    @Override
    public void updateOrderStatus(
            int orderId, String status) {

        try (Connection con = DBConnection.getConnection();

             PreparedStatement pstmt =
                 con.prepareStatement(UPDATE_ORDER_STATUS)) {

            pstmt.setString(1, status);

            pstmt.setInt(2, orderId);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {

                System.out.println(
                    "Order status updated successfully!"
                );

            } else {

                System.out.println("No rows affected!");
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Failed to update order status", e
            );
        }
    }


    // Helper Method 1: Map ResultSet to Order Object

    private Order mapOrder(ResultSet rs)
            throws SQLException {

        Order order = new Order();

        order.setOrderId(
            rs.getInt("OrderID")
        );

        order.setUserId(
            rs.getInt("UserID")
        );

        order.setRestaurantId(
            rs.getInt("RestaurantID")
        );

        order.setOrderDate(
            rs.getObject(
                "OrderDate", LocalDateTime.class
            )
        );

        order.setTotalAmount(
            rs.getBigDecimal("TotalAmount")
        );

        order.setStatus(
            rs.getString("Status")
        );

        order.setPaymentMethod(
            rs.getString("PaymentMethod")
        );

        return order;
    }


    // Helper Method 2: Set PreparedStatement Parameters

    private void setOrderParameters(
            PreparedStatement pstmt, Order order)
            throws SQLException {

        pstmt.setInt(1, order.getUserId());

        pstmt.setInt(2, order.getRestaurantId());

        pstmt.setBigDecimal(3, order.getTotalAmount());

        pstmt.setString(4, order.getStatus());

        pstmt.setString(5, order.getPaymentMethod());
    }


    // Helper Method 3: Retrieve Multiple Orders

    private List<Order> fetchOrders(
            String query, Integer id) {

        List<Order> orders = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();

             PreparedStatement pstmt =
                 con.prepareStatement(query)) {

            if (id != null) {

                pstmt.setInt(1, id);
            }

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    orders.add(mapOrder(rs));
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Failed to retrieve orders", e
            );
        }

        return orders;
    }
}
