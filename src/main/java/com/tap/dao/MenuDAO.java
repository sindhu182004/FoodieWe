package com.tap.dao;

import java.util.List;
import com.tap.model.Menu;

public interface MenuDAO {

    // Create - Add a new food item
    void addMenu(Menu menu);

    // Read - Retrieve a food item by ID
    Menu getMenu(int menuId);

    // Update - Modify food item details
    void updateMenu(Menu menu);

    // Delete - Remove a food item by ID
    void deleteMenu(int menuId);

    // Retrieve all food items
    List<Menu> getAllMenus();

    // Retrieve food items of a particular restaurant
    List<Menu> getMenusByRestaurant(int restaurantId);

    // Retrieve available food items of a restaurant
    List<Menu> getAvailableMenusByRestaurant(int restaurantId);

}