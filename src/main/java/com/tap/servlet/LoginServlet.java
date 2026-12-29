package com.tap.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.mindrot.jbcrypt.BCrypt;

import com.tap.dao.UserDAO;
import com.tap.daoimpl.UserDAOImpl;
import com.tap.model.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        // 1. Retrieve login details
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // 2. Validate input
        if (email == null || email.isBlank() ||
            password == null || password.isBlank()) {

            response.sendError(400,
                "Email and password are required");
            return;
        }

        email = email.trim();

        try {

            // 3. Retrieve user from database
            UserDAO userDAO = new UserDAOImpl();
            User user = userDAO.getUserByEmail(email);

            // 4. Verify credentials
            boolean validPassword = false;

            if (user != null &&
                user.getPassword() != null &&
                password.getBytes(
                    java.nio.charset.StandardCharsets.UTF_8
                ).length <= 72) {

                try {
                    validPassword = BCrypt.checkpw(
                        password, user.getPassword()
                    );
                } catch (IllegalArgumentException e) {
                    validPassword = false;
                }
            }

            if (!validPassword) {
                response.sendError(401,
                    "Invalid email or password");
                return;
            }

            // 5. Invalidate any existing session
            HttpSession oldSession =
                request.getSession(false);

            if (oldSession != null) {
                oldSession.invalidate();
            }

            // 6. Create a new session
            HttpSession session = request.getSession();

            session.setAttribute("userId", user.getUserId());
            session.setAttribute("username", user.getUsername());
            session.setAttribute("role", user.getRole());

            // Session expires after 30 minutes of inactivity
            session.setMaxInactiveInterval(30 * 60);

            // 7. Redirect to restaurant page
            response.sendRedirect(
                request.getContextPath() + "/restaurants"
            );

        } catch (RuntimeException e) {

            log("Login failed", e);

            response.sendError(500,
                "Login failed. Please try again.");
        }
    }
}
