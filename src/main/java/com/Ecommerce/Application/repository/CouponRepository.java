package com.Ecommerce.Application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Ecommerce.Application.entity.Coupon;

public interface CouponRepository extends JpaRepository<Coupon, Long> {

	Coupon findByCouponCode(String couponCode);
}
