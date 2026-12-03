package com.Ecommerce.Application.server;

import java.util.List;

import com.Ecommerce.Application.entity.Wishlist;

public interface WishlistService {

	Wishlist saveWishlist(Wishlist wishlist);

	List<Wishlist> getAllWishlists();

	Wishlist getWishlistById(Long id);

	Wishlist updateWishlist(Long id, Wishlist wishlist);

	void deleteWishlist(Long id);
}
