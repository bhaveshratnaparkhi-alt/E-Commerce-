package com.study.ecommerce.services;

import java.util.List;

import com.study.ecommerce.entities.Order;

public interface OrderService {

	Order createOrder(String userId, Integer addressId);
	List<Order> getOrder(String userId);
	
	Order getOrder(Integer orderId);
}
