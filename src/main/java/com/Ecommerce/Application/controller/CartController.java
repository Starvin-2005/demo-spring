package com.Ecommerce.Application.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Application.entity.Cart;
import com.Ecommerce.Application.server.CartService;

@RestController
@RequestMapping("/api/carts")
public class CartController {

	private final CartService service;

	public CartController(CartService service) {
		this.service = service;
	}

	@PostMapping
	public Cart save(@RequestBody Cart cart) {
		return service.saveCart(cart);
	}

	@GetMapping
	public List<Cart> getAll() {
		return service.getAllCarts();
	}

	@GetMapping("/{id}")
	public Cart getById(@PathVariable Long id) {
		return service.getCartById(id);
	}

	@PutMapping("/{id}")
	public Cart update(@PathVariable Long id, @RequestBody Cart cart) {
		return service.updateCart(id, cart);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.deleteCart(id);
		return "Cart deleted successfully";
	}
}
