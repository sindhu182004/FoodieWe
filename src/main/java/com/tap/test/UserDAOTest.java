
package com.tap.test;

import com.tap.dao.UserDAO;
import com.tap.daoimpl.UserDAOImpl;
import com.tap.model.User;

public class UserDAOTest {

    public static void main(String[] args) {

        UserDAO dao = new UserDAOImpl();

        User user = dao.getUserByEmail(
                "daotest@example.com");

        if (user != null) {

            int userId = user.getUserId();

            System.out.println("Deleting User:");
            System.out.println("ID: " + userId);
            System.out.println("Name: " + user.getUsername());

            dao.deleteUser(userId);

            User deletedUser = dao.getUser(userId);

            if (deletedUser == null) {

                System.out.println(
                    "Deletion verified successfully!");

            } else {

                System.out.println("Deletion failed!");
            }

        } else {

            System.out.println("Test user not found!");
        }
    }
}

