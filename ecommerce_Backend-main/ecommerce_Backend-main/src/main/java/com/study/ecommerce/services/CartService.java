package com.study.ecommerce.services;

import com.study.ecommerce.entities.Cart;
import com.study.ecommerce.entities.CartItem;

public interface CartService {

	// to fetch the Cart of User Whose id is Provided
	Cart getCart(String  UserId);
	
	Cart addtoCart(String UserId,Integer productId, CartItem cartItem );
	
	void deletCartItem(Integer certItemId);

	void deleteCartItem(Integer cartItemId);
}
