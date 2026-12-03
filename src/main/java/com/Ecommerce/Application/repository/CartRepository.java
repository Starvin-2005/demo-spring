package com.Ecommerce.Application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Ecommerce.Application.entity.Cart;

public interface CartRepository extends JpaRepository<Cart, Long> {

	Cart findByUserUserId(Long userId);
}
