
package com.tap.test;

//import java.util.List;
//import java.math.BigDecimal;

import com.tap.dao.OrderDAO;
import com.tap.daoimpl.OrderDAOImpl;
import com.tap.model.Order;

public class OrderDAOTest {

	public static void main(String[] args) {

	    OrderDAO dao = new OrderDAOImpl();

	    int orderId = 11;

	    Order order = dao.getOrder(orderId);

	    if (order != null) {

	        dao.deleteOrder(orderId);

	        if (dao.getOrder(orderId) == null) {

	            System.out.println("Deletion verified!");

	        } else {

	            System.out.println("Deletion failed!");
	        }

	        System.out.println("Total Orders: "
	                + dao.getAllOrders().size());

	    } else {

	        System.out.println("Order not found!");
	    }
	}
}
