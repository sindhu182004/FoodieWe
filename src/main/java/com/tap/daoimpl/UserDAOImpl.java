
package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.UserDAO;
import com.tap.model.User;
import com.tap.util.DBConnection;

public class UserDAOImpl implements UserDAO {

    // SQL queries

    private static final String INSERT_USER =
            "INSERT INTO User "
            + "(Username, Password, Email, Address, Role) "
            + "VALUES (?, ?, ?, ?, ?)";

    private static final String SELECT_USER =
            "SELECT * FROM User WHERE UserID = ?";

    private static final String UPDATE_USER =
            "UPDATE User SET "
            + "Username = ?, Email = ?, Address = ? "
            + "WHERE UserID = ?";

    private static final String DELETE_USER =
            "DELETE FROM User WHERE UserID = ?";

    private static final String SELECT_ALL_USERS =
            "SELECT * FROM User";

    private static final String SELECT_USER_BY_EMAIL =
            "SELECT * FROM User WHERE Email = ?";


    // 1. Add User

    @Override
    public void addUser(User user) {

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                    con.prepareStatement(INSERT_USER)
        ) {

            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getEmail());
            pstmt.setString(4, user.getAddress());
            pstmt.setString(5, user.getRole());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("User added successfully!");
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Failed to add user", e);
        }
    }


    // 2. Get User by ID

    @Override
    public User getUser(int userId) {

        User user = null;

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                    con.prepareStatement(SELECT_USER)
        ) {

            pstmt.setInt(1, userId);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {
                    user = mapUser(rs);
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Failed to retrieve user", e);
        }

        return user;
    }


    // 3. Update User

    @Override
    public void updateUser(User user) {

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                    con.prepareStatement(UPDATE_USER)
        ) {

            pstmt.setString(1, user.getUsername());
            pstmt.setString(2, user.getEmail());
            pstmt.setString(3, user.getAddress());
            pstmt.setInt(4, user.getUserId());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("User updated successfully!");
            } else {
                System.out.println("No rows affected!");
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Failed to update user", e);
        }
    }


    // 4. Delete User

    @Override
    public void deleteUser(int userId) {

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                    con.prepareStatement(DELETE_USER)
        ) {

            pstmt.setInt(1, userId);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println("User deleted successfully!");
            } else {
                System.out.println("User not found!");
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Failed to delete user", e);
        }
    }


    // 5. Get All Users

    @Override
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                    con.prepareStatement(SELECT_ALL_USERS);
            ResultSet rs = pstmt.executeQuery()
        ) {

            while (rs.next()) {

                users.add(mapUser(rs));
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Failed to retrieve users", e);
        }

        return users;
    }


    // 6. Get User by Email

    @Override
    public User getUserByEmail(String email) {

        User user = null;

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                    con.prepareStatement(SELECT_USER_BY_EMAIL)
        ) {

            pstmt.setString(1, email);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {

                    user = mapUser(rs);
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Failed to retrieve user by email", e);
        }

        return user;
    }


    // Private helper method

    private User mapUser(ResultSet rs) throws SQLException {

        User user = new User();

        user.setUserId(rs.getInt("UserID"));
        user.setUsername(rs.getString("Username"));
        user.setPassword(rs.getString("Password"));
        user.setEmail(rs.getString("Email"));
        user.setAddress(rs.getString("Address"));
        user.setRole(rs.getString("Role"));
        user.setPhoneNumber(rs.getString("PhoneNumber"));

        user.setCreatedDate(
            rs.getObject("CreatedDate", LocalDateTime.class)
        );

        user.setLastLoginDate(
            rs.getObject("LastLoginDate", LocalDateTime.class)
        );

        return user;
    }

@Override
public void updateProfile(User user) {

    String sql = "UPDATE User SET "
            + "Username = ?, "
            + "Email = ?, "
            + "PhoneNumber = ?, "
            + "Address = ? "
            + "WHERE UserID = ?";

    try (Connection connection = DBConnection.getConnection();

         PreparedStatement preparedStatement =
                 connection.prepareStatement(sql)) {

        preparedStatement.setString(1, user.getUsername());

        preparedStatement.setString(2, user.getEmail());

        preparedStatement.setString(3, user.getPhoneNumber());

        preparedStatement.setString(4, user.getAddress());

        preparedStatement.setInt(5, user.getUserId());

        int rows = preparedStatement.executeUpdate();

        if (rows == 0) {
            throw new RuntimeException("User not found.");
        }

    } catch (SQLException e) {

        throw new RuntimeException(
                "Unable to update customer profile.", e);
    }
}

}
