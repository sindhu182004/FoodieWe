
package com.tap.test;

//import java.util.List;

import com.tap.dao.RestaurantDAO;
import com.tap.daoimpl.RestaurantDAOImpl;
import com.tap.model.Restaurant;

public class RestaurantDAOTest { 

	public static void main(String[] args) {

	    RestaurantDAO dao = new RestaurantDAOImpl();

	    int restaurantId = 11;

	    Restaurant restaurant =
	            dao.getRestaurant(restaurantId);

	    if (restaurant != null &&
	        "DAO Test Restaurant".equals(restaurant.getName())) {

	        dao.deleteRestaurant(restaurantId);

	        Restaurant deletedRestaurant =
	                dao.getRestaurant(restaurantId);

	        if (deletedRestaurant == null) {

	            System.out.println("Deletion verified!");

	        } else {

	            System.out.println("Deletion failed!");
	        }

	        System.out.println("Total Restaurants: "
	                + dao.getAllRestaurants().size());

	    } else {

	        System.out.println("Test restaurant not found!");
	    }
	}
}
