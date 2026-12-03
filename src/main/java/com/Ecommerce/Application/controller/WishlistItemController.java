package com.Ecommerce.Application.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Application.entity.WishlistItem;
import com.Ecommerce.Application.server.WishlistItemService;

@RestController
@RequestMapping("/api/wishlist-items")
public class WishlistItemController {

	private final WishlistItemService service;

	public WishlistItemController(WishlistItemService service) {
		this.service = service;
	}

	@PostMapping
	public WishlistItem save(@RequestBody WishlistItem item) {
		return service.saveWishlistItem(item);
	}

	@GetMapping
	public List<WishlistItem> getAll() {
		return service.getAllWishlistItems();
	}

	@GetMapping("/{id}")
	public WishlistItem getById(@PathVariable Long id) {
		return service.getWishlistItemById(id);
	}

	@PutMapping("/{id}")
	public WishlistItem update(@PathVariable Long id, @RequestBody WishlistItem item) {
		return service.updateWishlistItem(id, item);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.deleteWishlistItem(id);
		return "Wishlist item deleted successfully";
	}
}
