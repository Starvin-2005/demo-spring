package com.Ecommerce.Application.server.impl;

import java.util.List;
import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.Coupon;
import com.Ecommerce.Application.repository.CouponRepository;
import com.Ecommerce.Application.server.CouponService;

@Service
public class CouponServiceImpl implements CouponService {

	private final CouponRepository repository;

	public CouponServiceImpl(CouponRepository repository) {
		this.repository = repository;
	}

	public Coupon saveCoupon(Coupon coupon) {
		return repository.save(coupon);
	}

	public List<Coupon> getAllCoupons() {
		return repository.findAll();
	}

	public Coupon getCouponById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Coupon not found"));
	}

	public Coupon updateCoupon(Long id, Coupon coupon) {
		Coupon old = getCouponById(id);

		old.setCouponCode(coupon.getCouponCode());
		old.setDiscountPercentage(coupon.getDiscountPercentage());
		old.setExpiryDate(coupon.getExpiryDate());
		old.setMinimumAmount(coupon.getMinimumAmount());

		return repository.save(old);
	}

	public void deleteCoupon(Long id) {
		repository.deleteById(id);
	}
}
