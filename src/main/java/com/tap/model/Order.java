package com.tap.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Order {

    private int orderId;
    private int userId;
    private int restaurantId;
    private LocalDateTime orderDate;
    private BigDecimal totalAmount;
    private String status;
    private String paymentMethod;

    // Zero-parameter constructor
    public Order() {
    }

    // New-order constructor
    public Order(int userId, int restaurantId,
                 BigDecimal totalAmount,
                 String paymentMethod) {

        this.userId = userId;
        this.restaurantId = restaurantId;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.status = "Pending";
    }

    // Full parameterized constructor
    public Order(int orderId, int userId,
                 int restaurantId, LocalDateTime orderDate,
                 BigDecimal totalAmount, String status,
                 String paymentMethod) {

        this.orderId = orderId;
        this.userId = userId;
        this.restaurantId = restaurantId;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentMethod = paymentMethod;
    }

	public int getOrderId() {
		return orderId;
	}

	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getRestaurantId() {
		return restaurantId;
	}

	public void setRestaurantId(int restaurantId) {
		this.restaurantId = restaurantId;
	}

	public LocalDateTime getOrderDate() {
		return orderDate;
	}

	public void setOrderDate(LocalDateTime orderDate) {
		this.orderDate = orderDate;
	}

	public BigDecimal getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getPaymentMethod() {
		return paymentMethod;
	}

	public void setPaymentMethod(String paymentMethod) {
		this.paymentMethod = paymentMethod;
	}
    
    
	@Override
	public String toString() {
	    return "Order [orderId=" + orderId
	            + ", userId=" + userId
	            + ", restaurantId=" + restaurantId
	            + ", orderDate=" + orderDate
	            + ", totalAmount=" + totalAmount
	            + ", status=" + status
	            + ", paymentMethod=" + paymentMethod
	            + "]";
	}
	
	
	
	
}