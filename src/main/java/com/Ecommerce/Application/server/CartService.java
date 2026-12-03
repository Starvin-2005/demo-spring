package com.Ecommerce.Application.server;

	import java.util.List;

import com.Ecommerce.Application.entity.Cart;

	public interface CartService {

	    Cart saveCart(Cart cart);

	    List<Cart> getAllCarts();

	    Cart getCartById(Long id);

	    Cart updateCart(Long id, Cart cart);

	    void deleteCart(Long id);
	}

