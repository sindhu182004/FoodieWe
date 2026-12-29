
package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.RestaurantDAO;
import com.tap.model.Restaurant;
import com.tap.util.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {

    // SQL Queries

    private static final String INSERT_RESTAURANT =
            "INSERT INTO Restaurant "
            + "(Name, CuisineType, DeliveryTime, Address, "
            + "Rating, IsActive, ImagePath) "
            + "VALUES (?, ?, ?, ?, ?, ?, ?)";

    private static final String SELECT_RESTAURANT =
            "SELECT * FROM Restaurant WHERE RestaurantID = ?";

    private static final String UPDATE_RESTAURANT =
            "UPDATE Restaurant SET "
            + "Name = ?, CuisineType = ?, DeliveryTime = ?, "
            + "Address = ?, Rating = ?, IsActive = ?, "
            + "ImagePath = ? WHERE RestaurantID = ?";

    private static final String DELETE_RESTAURANT =
            "DELETE FROM Restaurant WHERE RestaurantID = ?";

    private static final String SELECT_ALL_RESTAURANTS =
            "SELECT * FROM Restaurant";

    private static final String SELECT_ACTIVE_RESTAURANTS =
            "SELECT * FROM Restaurant WHERE IsActive = TRUE";


    // 1. Add Restaurant

    @Override
    public void addRestaurant(Restaurant restaurant) {

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                    con.prepareStatement(INSERT_RESTAURANT)
        ) {

            setRestaurantParameters(pstmt, restaurant);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println(
                        "Restaurant added successfully!");
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Failed to add restaurant", e);
        }
    }


    // 2. Get Restaurant by ID

    @Override
    public Restaurant getRestaurant(int restaurantId) {

        Restaurant restaurant = null;

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                    con.prepareStatement(SELECT_RESTAURANT)
        ) {

            pstmt.setInt(1, restaurantId);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {
                    restaurant = mapRestaurant(rs);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Failed to retrieve restaurant", e);
        }

        return restaurant;
    }


    // 3. Update Restaurant

    @Override
    public void updateRestaurant(Restaurant restaurant) {

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                    con.prepareStatement(UPDATE_RESTAURANT)
        ) {

            setRestaurantParameters(pstmt, restaurant);

            pstmt.setInt(8, restaurant.getRestaurantId());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println(
                        "Restaurant updated successfully!");
            } else {
                System.out.println("No rows affected!");
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Failed to update restaurant", e);
        }
    }


    // 4. Delete Restaurant

    @Override
    public void deleteRestaurant(int restaurantId) {

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                    con.prepareStatement(DELETE_RESTAURANT)
        ) {

            pstmt.setInt(1, restaurantId);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println(
                        "Restaurant deleted successfully!");
            } else {
                System.out.println("Restaurant not found!");
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Failed to delete restaurant", e);
        }
    }


    // 5. Get All Restaurants

    @Override
    public List<Restaurant> getAllRestaurants() {

        return fetchRestaurants(SELECT_ALL_RESTAURANTS);
    }


    // 6. Get Active Restaurants

    @Override
    public List<Restaurant> getActiveRestaurants() {

        return fetchRestaurants(SELECT_ACTIVE_RESTAURANTS);
    }


    // Helper Method 1: Map ResultSet to Restaurant

    private Restaurant mapRestaurant(ResultSet rs)
            throws SQLException {

        Restaurant restaurant = new Restaurant();

        restaurant.setRestaurantId(
                rs.getInt("RestaurantID"));

        restaurant.setName(
                rs.getString("Name"));

        restaurant.setCuisineType(
                rs.getString("CuisineType"));

        restaurant.setDeliveryTime(
                rs.getInt("DeliveryTime"));

        restaurant.setAddress(
                rs.getString("Address"));

        restaurant.setRating(
                rs.getDouble("Rating"));

        restaurant.setActive(
                rs.getBoolean("IsActive"));

        restaurant.setImagePath(
                rs.getString("ImagePath"));

        return restaurant;
    }


    // Helper Method 2: Bind common parameters

    private void setRestaurantParameters(
            PreparedStatement pstmt,
            Restaurant restaurant) throws SQLException {

        pstmt.setString(1, restaurant.getName());
        pstmt.setString(2, restaurant.getCuisineType());
        pstmt.setInt(3, restaurant.getDeliveryTime());
        pstmt.setString(4, restaurant.getAddress());
        pstmt.setDouble(5, restaurant.getRating());
        pstmt.setBoolean(6, restaurant.isActive());
        pstmt.setString(7, restaurant.getImagePath());
    }


    // Helper Method 3: Retrieve multiple restaurants

    private List<Restaurant> fetchRestaurants(String query) {

        List<Restaurant> restaurants = new ArrayList<>();

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                    con.prepareStatement(query);
            ResultSet rs = pstmt.executeQuery()
        ) {

            while (rs.next()) {
                restaurants.add(mapRestaurant(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Failed to retrieve restaurants", e);
        }

        return restaurants;
    }
}

