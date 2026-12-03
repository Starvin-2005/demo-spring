package com.Ecommerce.Application.server.impl;

import java.util.List;
import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.CartItem;
import com.Ecommerce.Application.repository.CartItemRepository;
import com.Ecommerce.Application.server.CartItemService;

@Service
public class CartItemServiceImpl implements CartItemService {

	private final CartItemRepository repository;

	public CartItemServiceImpl(CartItemRepository repository) {
		this.repository = repository;
	}

	public CartItem saveCartItem(CartItem item) {
		return repository.save(item);
	}

	public List<CartItem> getAllCartItems() {
		return repository.findAll();
	}

	public CartItem getCartItemById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Cart item not found"));
	}

	public CartItem updateCartItem(Long id, CartItem item) {
		CartItem old = getCartItemById(id);
		old.setQuantity(item.getQuantity());
		old.setPrice(item.getPrice());
		old.setCart(item.getCart());
		old.setProduct(item.getProduct());
		return repository.save(old);
	}

	public void deleteCartItem(Long id) {
		repository.deleteById(id);
	}
}
