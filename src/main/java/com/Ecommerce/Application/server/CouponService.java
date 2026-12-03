package com.Ecommerce.Application.server;

import java.util.List;

import com.Ecommerce.Application.entity.Coupon;

public interface CouponService {

	Coupon saveCoupon(Coupon coupon);

	List<Coupon> getAllCoupons();

	Coupon getCouponById(Long id);

	Coupon updateCoupon(Long id, Coupon coupon);

	void deleteCoupon(Long id);
}
