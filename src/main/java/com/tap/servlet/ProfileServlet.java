
package com.tap.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.tap.dao.UserDAO;
import com.tap.daoimpl.UserDAOImpl;
import com.tap.model.User;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private UserDAO userDAO;

    @Override
    public void init() throws ServletException {

        userDAO = new UserDAOImpl();
    }

    // GET: Display logged-in customer's profile

    @Override
    protected void doGet(
            HttpServletRequest request,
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

        int userId = (Integer) session.getAttribute("userId");

        try {

            User user = userDAO.getUser(userId);

            if (user == null) {

                session.invalidate();

                response.sendRedirect(
                    request.getContextPath() + "/login.html"
                );

                return;
            }

            request.setAttribute("user", user);

            if (Boolean.TRUE.equals(
                    session.getAttribute("profileUpdated"))) {

                request.setAttribute(
                    "successMessage",
                    "Your profile was updated successfully."
                );

                session.removeAttribute("profileUpdated");
            }

            request.getRequestDispatcher(
                "/WEB-INF/views/profile.jsp"
            ).forward(request, response);

        } catch (RuntimeException e) {

            throw new ServletException(
                "Unable to load customer profile.", e
            );
        }
    }

    // POST: Update customer profile

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        HttpSession session = request.getSession(false);

        if (session == null ||
            session.getAttribute("userId") == null) {

            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );

            return;
        }

        int userId = (Integer) session.getAttribute("userId");

        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String phoneNumber = request.getParameter("phoneNumber");
        String address = request.getParameter("address");

        username = username == null ? "" : username.trim();
        email = email == null ? "" : email.trim();
        phoneNumber = phoneNumber == null
                ? "" : phoneNumber.trim();
        address = address == null ? "" : address.trim();

        // Basic validation

        String errorMessage = null;

        if (username.isEmpty() || username.length() > 100) {

            errorMessage = "Enter a valid name.";

        } else if (!email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")
                || email.length() > 150) {

            errorMessage = "Enter a valid email address.";

        } else if (!phoneNumber.isEmpty() &&
                !phoneNumber.matches("\\+?[0-9]{7,15}")) {

            errorMessage = "Enter a valid phone number.";

        }

        if (errorMessage != null) {

            showProfileError(
                request, response, userId, errorMessage
            );

            return;
        }

        try {

            // Fetch the actual logged-in customer

            User user = userDAO.getUser(userId);

            if (user == null) {

                session.invalidate();

                response.sendRedirect(
                    request.getContextPath() + "/login.html"
                );

                return;
            }

            // Check whether another customer uses this email

            User existingUser = userDAO.getUserByEmail(email);

            if (existingUser != null &&
                existingUser.getUserId() != userId) {

                showProfileError(
                    request,
                    response,
                    userId,
                    "This email address is already registered."
                );

                return;
            }

            // Update only editable profile fields

            user.setUsername(username);
            user.setEmail(email);
            user.setPhoneNumber(
                phoneNumber.isEmpty() ? null : phoneNumber
            );
            user.setAddress(
                address.isEmpty() ? null : address
            );

            userDAO.updateProfile(user);

            // Refresh displayed username in the session

            session.setAttribute("username", username);

            session.setAttribute("profileUpdated", true);

            response.sendRedirect(
                request.getContextPath() + "/profile"
            );

        } catch (RuntimeException e) {

            throw new ServletException(
                "Unable to update customer profile.", e
            );
        }
    }

    private void showProfileError(
            HttpServletRequest request,
            HttpServletResponse response,
            int userId,
            String message)
            throws ServletException, IOException {

        User user = userDAO.getUser(userId);

        request.setAttribute("user", user);
        request.setAttribute("errorMessage", message);

        request.getRequestDispatcher(
            "/WEB-INF/views/profile.jsp"
        ).forward(request, response);
    }
}
