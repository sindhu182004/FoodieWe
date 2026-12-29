package com.tap.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.tap.dao.MenuDAO;
import com.tap.dao.RestaurantDAO;
import com.tap.daoimpl.MenuDAOImpl;
import com.tap.daoimpl.RestaurantDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Menu;
import com.tap.model.Restaurant;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // Display cart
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

        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        request.setAttribute("cart", cart);

        request.getRequestDispatcher(
            "/WEB-INF/views/cart.jsp"
        ).forward(request, response);
    }

    // Modify cart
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

        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        String action = request.getParameter("action");

        if (action == null) {
            response.sendError(400, "Action is required");
            return;
        }

        try {

            if ("clear".equals(action)) {

                cart.clear();

            } else {

                int menuId = Integer.parseInt(
                    request.getParameter("menuId")
                );

                switch (action) {

                    case "add":
                    case "increase":

                        MenuDAO menuDAO = new MenuDAOImpl();
                        Menu menu = menuDAO.getMenu(menuId);

                        if (menu == null ||
                            !menu.isAvailable()) {

                            response.sendError(404,
                                "Food item not available");
                            return;
                        }

                        RestaurantDAO restaurantDAO =
                            new RestaurantDAOImpl();

                        Restaurant restaurant =
                            restaurantDAO.getRestaurant(
                                menu.getRestaurantId()
                            );

                        if (restaurant == null ||
                            !restaurant.isActive()) {

                            response.sendError(409,
                                "Restaurant not available");
                            return;
                        }

                        // Allow only one restaurant per cart
                        for (CartItem item : cart.getItems()) {

                            if (item.getMenu().getRestaurantId()
                                    != menu.getRestaurantId()) {

                                response.sendError(409,
                                    "Clear your cart before adding "
                                    + "items from another restaurant");
                                return;
                            }
                        }

                        cart.addItem(menu, 1);
                        break;

                    case "decrease":

                        CartItem selectedItem = null;

                        for (CartItem item : cart.getItems()) {

                            if (item.getMenu().getMenuId()
                                    == menuId) {

                                selectedItem = item;
                                break;
                            }
                        }

                        if (selectedItem != null) {

                            cart.updateItem(
                                menuId,
                                selectedItem.getQuantity() - 1
                            );
                        }

                        break;

                    case "remove":

                        cart.removeItem(menuId);
                        break;

                    default:

                        response.sendError(400,
                            "Invalid cart action");
                        return;
                }
            }

            session.setAttribute("cart", cart);

            response.sendRedirect(
                request.getContextPath() + "/cart"
            );

        } catch (IllegalArgumentException e) {

            response.sendError(400,
                "Invalid cart request");

        } catch (RuntimeException e) {

            log("Cart operation failed", e);

            response.sendError(500,
                "Unable to update cart");
        }
    }
}