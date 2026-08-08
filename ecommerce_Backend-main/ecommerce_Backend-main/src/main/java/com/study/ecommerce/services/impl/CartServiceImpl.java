package com.study.ecommerce.services.impl;

import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.study.ecommerce.entities.Cart;
import com.study.ecommerce.entities.CartItem;

import com.study.ecommerce.entities.Product;
import com.study.ecommerce.entities.User;
import com.study.ecommerce.repositories.CartItemRepository;
import com.study.ecommerce.repositories.CartRepository;
import com.study.ecommerce.repositories.ProductRepository;
import com.study.ecommerce.repositories.UserRepository;
import com.study.ecommerce.services.CartService;

@Service
public class CartServiceImpl implements CartService {

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private CartRepository cartRepository;
	
	@Autowired
	private ProductRepository productRepository;
	
	@Autowired
	private CartItemRepository cartItemRepository;
	
	@Override
	public Cart getCart(String userId) {
		User user= userRepository.findById(userId)
				.orElseThrow(()-> new RuntimeException("user not found"));
		
		Cart cart = user.getCart();
		if(cart == null)
		{
			cart = new Cart();
			cart.setUser(user);
			cart.setCartItem(new ArrayList<CartItem>());
			cart=cartRepository.save(cart);
		}
		
		return cart;
	}

	@Override
	public Cart addtoCart(String UserId, Integer productId, CartItem cartItem) {
		
		Cart cart= getCart(UserId);
		
				Product product = productRepository.findById(productId)
						.orElseThrow(()-> new RuntimeException("Peoduct not found"));
				
						for(CartItem item:cart.getCartItem())
						{
							if(item.getProduct().getId().equals(productId))
							{
								item.setQuantity(item.getQuantity()+cartItem.getQuantity());
							}
						}
				
				
				
				
				cartItem.setProduct(product);
				cartItem.setCart(cart);
				
				cartItemRepository.save(cartItem);
		return getCart(UserId);
	}

	

	@Override
	public void deleteCartItem(Integer cartItemId) {
		
		CartItem cartItem = cartItemRepository.findById(cartItemId)
		.orElseThrow(()->new RuntimeException("CartItem Not Found"));
		
		cartItemRepository.delete(cartItem);
		
	}

	@Override
	public void deletCartItem(Integer certItemId) {
		// TODO Auto-generated method stub
		
	}

	

	
}
