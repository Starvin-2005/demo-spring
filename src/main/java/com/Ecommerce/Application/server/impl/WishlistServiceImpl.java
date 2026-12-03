package com.Ecommerce.Application.server.impl;

import java.util.List;
import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.Wishlist;
import com.Ecommerce.Application.repository.WishlistRepository;
import com.Ecommerce.Application.server.WishlistService;

@Service
public class WishlistServiceImpl implements WishlistService {

	private final WishlistRepository repository;

	public WishlistServiceImpl(WishlistRepository repository) {
		this.repository = repository;
	}

	public Wishlist saveWishlist(Wishlist wishlist) {
		return repository.save(wishlist);
	}

	public List<Wishlist> getAllWishlists() {
		return repository.findAll();
	}

	public Wishlist getWishlistById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Wishlist not found"));
	}

	public Wishlist updateWishlist(Long id, Wishlist wishlist) {
		Wishlist old = getWishlistById(id);
		old.setUser(wishlist.getUser());
		return repository.save(old);
	}

	public void deleteWishlist(Long id) {
		repository.deleteById(id);
	}
}
