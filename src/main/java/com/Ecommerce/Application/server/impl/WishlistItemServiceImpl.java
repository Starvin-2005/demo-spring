package com.Ecommerce.Application.server.impl;

import java.util.List;
import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.WishlistItem;
import com.Ecommerce.Application.repository.WishlistItemRepository;
import com.Ecommerce.Application.server.WishlistItemService;

@Service
public class WishlistItemServiceImpl implements WishlistItemService {

	private final WishlistItemRepository repository;

	public WishlistItemServiceImpl(WishlistItemRepository repository) {
		this.repository = repository;
	}

	@Override
	public WishlistItem saveWishlistItem(WishlistItem item) {
		return repository.save(item);
	}

	@Override
	public List<WishlistItem> getAllWishlistItems() {
		return repository.findAll();
	}

	@Override
	public WishlistItem getWishlistItemById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("WishlistItem not found"));
	}

	@Override
	public void deleteWishlistItem(Long id) {
		repository.deleteById(id);
	}
	@Override
	public WishlistItem updateWishlistItem(Long id, WishlistItem item) {
	    WishlistItem existing = repository.findById(id)
	            .orElseThrow(() -> new RuntimeException("WishlistItem not found"));
	    existing.setWishlist(item.getWishlist());
	    existing.setProduct(item.getProduct());
	    return repository.save(existing);
	}
}