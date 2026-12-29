package com.tap.servlet;

import java.io.IOException;
import java.util.List;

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
import com.tap.model.Menu;
import com.tap.model.Restaurant;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Check user session
        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("userId") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );
            return;
        }

        // 2. Retrieve restaurant ID
        String id = request.getParameter("restaurantId");

        int restaurantId;

        // 3. Validate restaurant ID
        try {
            restaurantId = Integer.parseInt(id);

            if (restaurantId <= 0) {
                response.sendError(400,
                    "Invalid restaurant ID");
                return;
            }

        } catch (NumberFormatException e) {

            response.sendError(400,
                "Invalid restaurant ID");
            return;
        }

        try {

            // 4. Retrieve restaurant details
            RestaurantDAO restaurantDAO =
                new RestaurantDAOImpl();

            Restaurant restaurant =
                restaurantDAO.getRestaurant(restaurantId);

            // 5. Check restaurant availability
            if (restaurant == null ||
                !restaurant.isActive()) {

                response.sendError(404,
                    "Restaurant not available");
                return;
            }

            // 6. Retrieve available menu items
            MenuDAO menuDAO = new MenuDAOImpl();

            List<Menu> menus =
                menuDAO.getAvailableMenusByRestaurant(
                    restaurantId
                );

            // 7. Attach data to request
            request.setAttribute("restaurant", restaurant);
            request.setAttribute("menus", menus);

            // 8. Forward to JSP
            request.getRequestDispatcher(
                "/WEB-INF/views/menu.jsp"
            ).forward(request, response);

        } catch (RuntimeException e) {

            log("Failed to retrieve menu", e);

            response.sendError(500,
                "Unable to load menu");
        }
    }
}
