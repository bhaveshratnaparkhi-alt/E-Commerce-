package com.study.ecommerce.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.study.ecommerce.entities.Address;
import com.study.ecommerce.entities.Cart;
import com.study.ecommerce.entities.CartItem;
import com.study.ecommerce.entities.Order;
import com.study.ecommerce.entities.OrderItem;
import com.study.ecommerce.entities.User;
import com.study.ecommerce.repositories.AddressRepository;
import com.study.ecommerce.repositories.CartItemRepository;
import com.study.ecommerce.repositories.CartRepository;
import com.study.ecommerce.repositories.OrderRepository;
import com.study.ecommerce.repositories.OrderitemRepository;
import com.study.ecommerce.repositories.UserRepository;
import com.study.ecommerce.services.OrderService;

@Service
public class OrderServiceImpl implements OrderService {

	@Autowired
	private UserRepository userRepository;
	@Autowired
	private AddressRepository addressRepository;
	@Autowired
	private OrderRepository orderRepository;
	@Autowired
	private OrderitemRepository orderitemRepository;
	@Autowired
	private CartItemRepository cartItemRepository;
	
	
	
	
	@Override
	public Order createOrder(String userId, Integer addressId) {
		User user = userRepository.findById(userId)
				.orElseThrow(()->new RuntimeException("User Not Found"));
		
		Address address = addressRepository.findById(addressId)
				.orElseThrow(()->new RuntimeException("Address Not Found"));
		
		Cart cart= user.getCart();
		
		double total = 0;

		for (CartItem item : cart.getCartItem()) {
		    total += item.getProduct().getPrice() * item.getQuantity();
		}   
		    Order order=new Order();
		    
		    order.setUser(user);
		    order.setAddress(address);
		    order.setStatus("PLACED");
		    order.setPaymentStatus("SUCCESS");
		    
		    orderRepository.save(order);
		    
		    
		    for (CartItem items : cart.getCartItem()) {
		    		OrderItem orderItem= new OrderItem ();
		    		
		    		orderItem.setOrder(order);
		    		orderItem.setProduct(items.getProduct());
		    		orderItem.setQuantity(items.getQuantity());
		    		
		    		orderitemRepository.save(orderItem);
		    }
		    
		    cartItemRepository.deleteAll(cart.getCartItem());
		    return order;
		   
		    
		
	
	}

	@Override
	public List<Order> getOrder(String userId) {
		User user = userRepository.findById(userId)
				.orElseThrow(()->new RuntimeException("User Not Found"));
		
		List<Order> list = user.getOrder();
		return list;
	}

	@Override
	public Order getOrder(Integer orderId) {
		
		Order order = orderRepository.findById(orderId)
				.orElseThrow(()->new RuntimeException("Order Not Found"));
		
		
		
		return order;
	}

}
