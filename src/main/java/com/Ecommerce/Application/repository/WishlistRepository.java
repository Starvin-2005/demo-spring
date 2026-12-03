package com.Ecommerce.Application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Ecommerce.Application.entity.Wishlist;

public interface WishlistRepository extends JpaRepository<Wishlist, Long> {

	Wishlist findByUserUserId(Long userId);
}
