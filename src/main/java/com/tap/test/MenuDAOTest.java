
package com.tap.test;

//import java.math.BigDecimal;
//import java.util.List;

import com.tap.dao.MenuDAO;
import com.tap.daoimpl.MenuDAOImpl;
import com.tap.model.Menu;

public class MenuDAOTest {

	public static void main(String[] args) {

	    MenuDAO dao = new MenuDAOImpl();

	    int menuId = 31;

	    Menu menu = dao.getMenu(menuId);

	    if (menu != null &&
	        "DAO Test Idli".equals(menu.getItemName())) {

	        menu.setAvailable(false);

	        dao.updateMenu(menu);

	        System.out.println("Total Menu Items: "
	                + dao.getAllMenus().size());

	        System.out.println("Udupi Kitchen Menus: "
	                + dao.getMenusByRestaurant(1).size());

	        System.out.println("Available Menus: "
	                + dao.getAvailableMenusByRestaurant(1).size());

	        Menu savedMenu = dao.getMenu(menuId);

	        System.out.println("IsAvailable: "
	                + savedMenu.isAvailable());

	    } else {

	        System.out.println("Test menu not found!");
	    }
	}
}
