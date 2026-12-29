package com.tap.dao;

import java.util.List;
import com.tap.model.Restaurant;

public interface RestaurantDAO {

    // Create - Add a new restaurant
    void addRestaurant(Restaurant restaurant);

    // Read - Retrieve restaurant by ID
    Restaurant getRestaurant(int restaurantId);

    // Update - Modify restaurant details
    void updateRestaurant(Restaurant restaurant);

    // Delete - Remove restaurant by ID
    void deleteRestaurant(int restaurantId);

    // Retrieve all restaurants
    List<Restaurant> getAllRestaurants();

    // Retrieve only active restaurants
    List<Restaurant> getActiveRestaurants();

}