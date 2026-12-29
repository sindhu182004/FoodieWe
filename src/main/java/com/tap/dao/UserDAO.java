package com.tap.dao;

import java.util.List;
import com.tap.model.User;

public interface UserDAO {

    // Create - Register a new user
    void addUser(User user);

    // Read - Retrieve a user by ID
    User getUser(int userId);

    // Update - Modify user details
    void updateUser(User user);
    
    void updateProfile(User user);

    // Delete - Delete a user by ID
    void deleteUser(int userId);

    // Retrieve all users
    List<User> getAllUsers();

    // Retrieve a user by email
    User getUserByEmail(String email);

}