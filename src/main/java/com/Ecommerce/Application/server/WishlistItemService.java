package com.Ecommerce.Application.server;

import java.util.List;

import com.Ecommerce.Application.entity.WishlistItem;

public interface WishlistItemService {

	WishlistItem saveWishlistItem(WishlistItem item);

	List<WishlistItem> getAllWishlistItems();

	WishlistItem getWishlistItemById(Long id);

	WishlistItem updateWishlistItem(Long id, WishlistItem item);

	void deleteWishlistItem(Long id);
}
