package com.Ecommerce.Application.server.impl;

import java.util.List;
import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.Cart;
import com.Ecommerce.Application.repository.CartRepository;
import com.Ecommerce.Application.server.CartService;

@Service
public class CartServiceImpl implements CartService {

	private final CartRepository repository;

	public CartServiceImpl(CartRepository repository) {
		this.repository = repository;
	}

	public Cart saveCart(Cart cart) {
		return repository.save(cart);
	}

	public List<Cart> getAllCarts() {
		return repository.findAll();
	}

	public Cart getCartById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Cart not found"));
	}

	public Cart updateCart(Long id, Cart cart) {
		Cart old = getCartById(id);
		old.setCreatedAt(cart.getCreatedAt());
		old.setUser(cart.getUser());
		return repository.save(old);
	}

	public void deleteCart(Long id) {
		repository.deleteById(id);
	}
}
