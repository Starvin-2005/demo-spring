package com.Ecommerce.Application.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Application.entity.CartItem;
import com.Ecommerce.Application.server.CartItemService;

@RestController
@RequestMapping("/api/cart-items")
public class CartItemController {

	private final CartItemService service;

	public CartItemController(CartItemService service) {
		this.service = service;
	}

	@PostMapping
	public CartItem save(@RequestBody CartItem item) {
		return service.saveCartItem(item);
	}

	@GetMapping
	public List<CartItem> getAll() {
		return service.getAllCartItems();
	}

	@GetMapping("/{id}")
	public CartItem getById(@PathVariable Long id) {
		return service.getCartItemById(id);
	}

	@PutMapping("/{id}")
	public CartItem update(@PathVariable Long id, @RequestBody CartItem item) {
		return service.updateCartItem(id, item);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.deleteCartItem(id);
		return "Cart item deleted successfully";
	}
}
