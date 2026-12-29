package com.tap.servlet;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.mindrot.jbcrypt.BCrypt;

import com.tap.dao.UserDAO;
import com.tap.daoimpl.UserDAOImpl;
import com.tap.model.User;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // 1. Retrieve registration details
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String address = request.getParameter("address");

        // 2. Required-field validation
        if (username == null || username.isBlank() ||
            email == null || email.isBlank() ||
            password == null || password.isBlank() ||
            address == null || address.isBlank()) {

            response.sendError(400, "All fields are required");
            return;
        }

        username = username.trim();
        email = email.trim();
        address = address.trim();

        // 3. Email format validation
        String emailPattern =
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        if (!email.matches(emailPattern)) {
            response.sendError(400, "Invalid email");
            return;
        }

        // 4. Password length validation
        if (password.length() < 8) {
            response.sendError(400,
                "Password must contain at least 8 characters");
            return;
        }

        // BCrypt maximum password size validation
        if (password.getBytes(StandardCharsets.UTF_8).length > 72) {
            response.sendError(400, "Password is too long");
            return;
        }

        try {

            // 5. Create DAO object
            UserDAO userDAO = new UserDAOImpl();

            // 6. Check duplicate email
            User existingUser = userDAO.getUserByEmail(email);

            if (existingUser != null) {
                response.sendError(409, "Email already registered");
                return;
            }

            // 7. Hash password
            String hashedPassword = BCrypt.hashpw(
                password, BCrypt.gensalt(12)
            );

            // 8. Create User object
            User user = new User(
                username, hashedPassword, email, address
            );

            // 9. Store user in database
            userDAO.addUser(user);

            // 10. Redirect to login page
            response.sendRedirect(
                request.getContextPath() + "/login.html"
            );

        } catch (RuntimeException e) {

            log("User registration failed", e);

            response.sendError(500,
                "Registration failed. Please try again.");
        }
    }
}