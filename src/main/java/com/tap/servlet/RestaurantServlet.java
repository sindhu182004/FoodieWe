package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.tap.dao.RestaurantDAO;
import com.tap.daoimpl.RestaurantDAOImpl;
import com.tap.model.Restaurant;

@WebServlet("/restaurants")
public class RestaurantServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Check whether the user is logged in
        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("userId") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );
            return;
        }

        try {

            // 2. Create DAO object
            RestaurantDAO restaurantDAO =
                new RestaurantDAOImpl();

            // 3. Retrieve active restaurants
            List<Restaurant> restaurants =
                restaurantDAO.getActiveRestaurants();

            // 4. Store restaurants in request
            request.setAttribute("restaurants", restaurants);

            // 5. Forward request to JSP
            request.getRequestDispatcher(
                "/WEB-INF/views/restaurants.jsp"
            ).forward(request, response);

        } catch (RuntimeException e) {

            log("Failed to retrieve restaurants", e);

            response.sendError(500,
                "Unable to load restaurants");
        }
    }
}