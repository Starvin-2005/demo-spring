package com.Ecommerce.Application.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Application.entity.Coupon;
import com.Ecommerce.Application.server.CouponService;

@RestController
@RequestMapping("/api/coupons")
public class CouponController {

	private final CouponService service;

	public CouponController(CouponService service) {
		this.service = service;
	}

	@PostMapping
	public Coupon save(@RequestBody Coupon coupon) {
		return service.saveCoupon(coupon);
	}

	@GetMapping
	public List<Coupon> getAll() {
		return service.getAllCoupons();
	}

	@GetMapping("/{id}")
	public Coupon getById(@PathVariable Long id) {
		return service.getCouponById(id);
	}

	@PutMapping("/{id}")
	public Coupon update(@PathVariable Long id, @RequestBody Coupon coupon) {
		return service.updateCoupon(id, coupon);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.deleteCoupon(id);
		return "Coupon deleted successfully";
	}
}
