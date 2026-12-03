package com.Ecommerce.Application.server;

import java.util.List;

import com.Ecommerce.Application.entity.CartItem;

public interface CartItemService {

	CartItem saveCartItem(CartItem item);

	List<CartItem> getAllCartItems();

	CartItem getCartItemById(Long id);

	CartItem updateCartItem(Long id, CartItem item);

	void deleteCartItem(Long id);
}
