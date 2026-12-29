package com.tap.servlet;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.util.DBConnection;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String SELECT_MENU =
        "SELECT m.RestaurantID, m.Price, m.IsAvailable, "
        + "r.IsActive FROM Menu m JOIN Restaurant r "
        + "ON m.RestaurantID = r.RestaurantID "
        + "WHERE m.MenuID = ? FOR UPDATE";

    private static final String INSERT_ORDER =
        "INSERT INTO OrderTable "
        + "(UserID, RestaurantID, TotalAmount, "
        + "Status, PaymentMethod) VALUES (?, ?, ?, ?, ?)";

    private static final String INSERT_ORDER_ITEM =
        "INSERT INTO OrderItem "
        + "(OrderID, MenuID, Quantity, ItemTotal) "
        + "VALUES (?, ?, ?, ?)";

    // Display checkout page
    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("userId") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );
            return;
        }

        Cart cart = (Cart) session.getAttribute("cart");

        if (cart == null || cart.getItems().isEmpty()) {

            response.sendRedirect(
                request.getContextPath() + "/cart"
            );
            return;
        }

        request.setAttribute("cart", cart);

        request.getRequestDispatcher(
            "/WEB-INF/views/checkout.jsp"
        ).forward(request, response);
    }

    // Place order
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("userId") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );
            return;
        }

        Cart cart = (Cart) session.getAttribute("cart");

        if (cart == null || cart.getItems().isEmpty()) {

            response.sendRedirect(
                request.getContextPath() + "/cart"
            );
            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        String paymentMethod =
            request.getParameter("paymentMethod");

        // Validate payment method
        if (!"Cash".equals(paymentMethod) &&
            !"UPI".equals(paymentMethod) &&
            !"Card".equals(paymentMethod)) {

            response.sendError(400,
                "Invalid payment method");
            return;
        }

        int orderId;
        BigDecimal totalAmount = BigDecimal.ZERO;

        try (Connection con = DBConnection.getConnection()) {

            // Start transaction
            con.setAutoCommit(false);

            try {

                List<CartItem> items =
                    new ArrayList<>(cart.getItems());

                List<BigDecimal> itemTotals =
                    new ArrayList<>();

                int restaurantId = -1;

                // Validate items and retrieve current prices
                try (PreparedStatement pstmt =
                         con.prepareStatement(SELECT_MENU)) {

                    for (CartItem item : items) {

                        if (item.getQuantity() <= 0) {
                            throw new IllegalArgumentException(
                                "Invalid quantity");
                        }

                        pstmt.setInt(
                            1, item.getMenu().getMenuId()
                        );

                        try (ResultSet rs =
                                 pstmt.executeQuery()) {

                            if (!rs.next() ||
                                !rs.getBoolean("IsAvailable") ||
                                !rs.getBoolean("IsActive")) {

                                throw new IllegalArgumentException(
                                    "Food item is unavailable");
                            }

                            int currentRestaurantId =
                                rs.getInt("RestaurantID");

                            if (restaurantId == -1) {

                                restaurantId =
                                    currentRestaurantId;

                            } else if (restaurantId
                                    != currentRestaurantId) {

                                throw new IllegalArgumentException(
                                    "Invalid restaurant selection");
                            }

                            BigDecimal price =
                                rs.getBigDecimal("Price");

                            // Reject checkout if price changed
                            if (price.compareTo(
                                    item.getMenu().getPrice()
                                ) != 0) {

                                throw new IllegalArgumentException(
                                    "Price changed. Remove and "
                                    + "add the item again");
                            }

                            BigDecimal itemTotal =
                                price.multiply(
                                    BigDecimal.valueOf(
                                        item.getQuantity()
                                    )
                                );

                            itemTotals.add(itemTotal);

                            totalAmount =
                                totalAmount.add(itemTotal);
                        }
                    }
                }

                // Insert order and retrieve generated OrderID
                try (PreparedStatement pstmt =
                         con.prepareStatement(
                             INSERT_ORDER,
                             Statement.RETURN_GENERATED_KEYS
                         )) {

                    pstmt.setInt(1, userId);
                    pstmt.setInt(2, restaurantId);
                    pstmt.setBigDecimal(3, totalAmount);
                    pstmt.setString(4, "Pending");
                    pstmt.setString(5, paymentMethod);

                    int rows = pstmt.executeUpdate();

                    if (rows != 1) {
                        throw new SQLException(
                            "Order creation failed");
                    }

                    try (ResultSet rs =
                             pstmt.getGeneratedKeys()) {

                        if (rs.next()) {

                            orderId = rs.getInt(1);

                        } else {

                            throw new SQLException(
                                "Order ID not generated");
                        }
                    }
                }

                // Insert all order items
                try (PreparedStatement pstmt =
                         con.prepareStatement(
                             INSERT_ORDER_ITEM
                         )) {

                    for (int i = 0; i < items.size(); i++) {

                        CartItem item = items.get(i);

                        pstmt.setInt(1, orderId);

                        pstmt.setInt(
                            2, item.getMenu().getMenuId()
                        );

                        pstmt.setInt(
                            3, item.getQuantity()
                        );

                        pstmt.setBigDecimal(
                            4, itemTotals.get(i)
                        );

                        pstmt.addBatch();
                    }

                    pstmt.executeBatch();
                }

                // Save all database changes
                con.commit();

            } catch (SQLException | RuntimeException e) {

                // Undo database changes
                con.rollback();
                throw e;
            }

        } catch (IllegalArgumentException e) {

            response.sendError(409, e.getMessage());
            return;

        } catch (SQLException | RuntimeException e) {

            log("Checkout failed", e);

            response.sendError(500,
                "Unable to place order");
            return;
        }

        // Clear cart only after successful transaction
        cart.clear();

        session.setAttribute("cart", cart);

        request.setAttribute("orderId", orderId);
        request.setAttribute("totalAmount", totalAmount);
        request.setAttribute("paymentMethod", paymentMethod);

        // Display order confirmation
        request.getRequestDispatcher(
            "/WEB-INF/views/order-success.jsp"
        ).forward(request, response);
    }
}