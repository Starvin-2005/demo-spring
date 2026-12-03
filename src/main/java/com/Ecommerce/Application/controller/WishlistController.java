package com.Ecommerce.Application.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Application.entity.Wishlist;
import com.Ecommerce.Application.server.WishlistService;

@RestController
@RequestMapping("/api/wishlists")
public class WishlistController {

	private final WishlistService service;

	public WishlistController(WishlistService service) {
		this.service = service;
	}

	@PostMapping
	public Wishlist save(@RequestBody Wishlist wishlist) {
		return service.saveWishlist(wishlist);
	}

	@GetMapping
	public List<Wishlist> getAll() {
		return service.getAllWishlists();
	}

	@GetMapping("/{id}")
	public Wishlist getById(@PathVariable Long id) {
		return service.getWishlistById(id);
	}

	@PutMapping("/{id}")
	public Wishlist update(@PathVariable Long id, @RequestBody Wishlist wishlist) {
		return service.updateWishlist(id, wishlist);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.deleteWishlist(id);
		return "Wishlist deleted successfully";
	}
}
