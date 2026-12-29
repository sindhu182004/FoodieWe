
package com.tap.daoimpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.MenuDAO;
import com.tap.model.Menu;
import com.tap.util.DBConnection;

public class MenuDAOImpl implements MenuDAO {

    // SQL QUERIES

    private static final String INSERT_MENU =
        "INSERT INTO Menu "
        + "(RestaurantID, ItemName, Description, "
        + "Price, IsAvailable, ImagePath) "
        + "VALUES (?, ?, ?, ?, ?, ?)";

    private static final String SELECT_MENU =
        "SELECT * FROM Menu WHERE MenuID = ?";

    private static final String UPDATE_MENU =
        "UPDATE Menu SET "
        + "RestaurantID = ?, ItemName = ?, "
        + "Description = ?, Price = ?, "
        + "IsAvailable = ?, ImagePath = ? "
        + "WHERE MenuID = ?";

    private static final String DELETE_MENU =
        "DELETE FROM Menu WHERE MenuID = ?";

    private static final String SELECT_ALL_MENUS =
        "SELECT * FROM Menu";

    private static final String SELECT_MENUS_BY_RESTAURANT =
        "SELECT * FROM Menu WHERE RestaurantID = ?";

    private static final String
        SELECT_AVAILABLE_MENUS_BY_RESTAURANT =
        "SELECT * FROM Menu WHERE RestaurantID = ? "
        + "AND IsAvailable = TRUE";


    // 1. ADD MENU

    @Override
    public void addMenu(Menu menu) {

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                con.prepareStatement(INSERT_MENU)
        ) {

            setMenuParameters(pstmt, menu);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println(
                    "Menu added successfully!");
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Failed to add menu", e);
        }
    }


    // 2. GET MENU BY ID

    @Override
    public Menu getMenu(int menuId) {

        Menu menu = null;

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                con.prepareStatement(SELECT_MENU)
        ) {

            pstmt.setInt(1, menuId);

            try (ResultSet rs = pstmt.executeQuery()) {

                if (rs.next()) {
                    menu = mapMenu(rs);
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Failed to retrieve menu", e);
        }

        return menu;
    }


    // 3. UPDATE MENU

    @Override
    public void updateMenu(Menu menu) {

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                con.prepareStatement(UPDATE_MENU)
        ) {

            setMenuParameters(pstmt, menu);

            pstmt.setInt(7, menu.getMenuId());

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println(
                    "Menu updated successfully!");
            } else {
                System.out.println("No rows affected!");
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Failed to update menu", e);
        }
    }


    // 4. DELETE MENU

    @Override
    public void deleteMenu(int menuId) {

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                con.prepareStatement(DELETE_MENU)
        ) {

            pstmt.setInt(1, menuId);

            int rows = pstmt.executeUpdate();

            if (rows > 0) {
                System.out.println(
                    "Menu deleted successfully!");
            } else {
                System.out.println("Menu not found!");
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Failed to delete menu", e);
        }
    }


    // 5. GET ALL MENUS

    @Override
    public List<Menu> getAllMenus() {

        return fetchMenus(SELECT_ALL_MENUS, null);
    }


    // 6. GET MENUS BY RESTAURANT

    @Override
    public List<Menu> getMenusByRestaurant(
            int restaurantId) {

        return fetchMenus(
            SELECT_MENUS_BY_RESTAURANT,
            restaurantId);
    }


    // 7. GET AVAILABLE MENUS BY RESTAURANT

    @Override
    public List<Menu> getAvailableMenusByRestaurant(
            int restaurantId) {

        return fetchMenus(
            SELECT_AVAILABLE_MENUS_BY_RESTAURANT,
            restaurantId);
    }


    // HELPER METHOD 1: MAP RESULTSET TO MENU

    private Menu mapMenu(ResultSet rs)
            throws SQLException {

        Menu menu = new Menu();

        menu.setMenuId(rs.getInt("MenuID"));
        menu.setRestaurantId(rs.getInt("RestaurantID"));
        menu.setItemName(rs.getString("ItemName"));
        menu.setDescription(rs.getString("Description"));
        menu.setPrice(rs.getBigDecimal("Price"));
        menu.setAvailable(rs.getBoolean("IsAvailable"));
        menu.setImagePath(rs.getString("ImagePath"));

        return menu;
    }


    // HELPER METHOD 2: SET SQL PARAMETERS

    private void setMenuParameters(
            PreparedStatement pstmt, Menu menu)
            throws SQLException {

        pstmt.setInt(1, menu.getRestaurantId());
        pstmt.setString(2, menu.getItemName());
        pstmt.setString(3, menu.getDescription());
        pstmt.setBigDecimal(4, menu.getPrice());
        pstmt.setBoolean(5, menu.isAvailable());
        pstmt.setString(6, menu.getImagePath());
    }


    // HELPER METHOD 3: FETCH LIST OF MENUS

    private List<Menu> fetchMenus(
            String query, Integer restaurantId) {

        List<Menu> menus = new ArrayList<>();

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pstmt =
                con.prepareStatement(query)
        ) {

            if (restaurantId != null) {

                pstmt.setInt(1, restaurantId);
            }

            try (ResultSet rs = pstmt.executeQuery()) {

                while (rs.next()) {

                    menus.add(mapMenu(rs));
                }
            }

        } catch (SQLException e) {

            throw new RuntimeException(
                "Failed to retrieve menus", e);
        }

        return menus;
    }
}

