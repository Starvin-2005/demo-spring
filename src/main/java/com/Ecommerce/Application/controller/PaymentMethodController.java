package com.Ecommerce.Application.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Application.entity.PaymentMethod;
import com.Ecommerce.Application.server.PaymentMethodService;

@RestController
@RequestMapping("/api/payment-methods")
public class PaymentMethodController {

	private final PaymentMethodService service;

	public PaymentMethodController(PaymentMethodService service) {
		this.service = service;
	}

	@PostMapping
	public PaymentMethod save(@RequestBody PaymentMethod method) {
		return service.savePaymentMethod(method);
	}

	@GetMapping
	public List<PaymentMethod> getAll() {
		return service.getAllPaymentMethods();
	}

	@GetMapping("/{id}")
	public PaymentMethod getById(@PathVariable Long id) {
		return service.getPaymentMethodById(id);
	}

	@PutMapping("/{id}")
	public PaymentMethod update(@PathVariable Long id, @RequestBody PaymentMethod method) {
		return service.updatePaymentMethod(id, method);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.deletePaymentMethod(id);
		return "Payment method deleted successfully";
	}
}
