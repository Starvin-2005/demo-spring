package com.Ecommerce.Application.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Application.entity.Payment;
import com.Ecommerce.Application.server.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

	private final PaymentService service;

	public PaymentController(PaymentService service) {
		this.service = service;
	}

	@PostMapping
	public Payment save(@RequestBody Payment payment) {
		return service.savePayment(payment);
	}

	@GetMapping
	public List<Payment> getAll() {
		return service.getAllPayments();
	}

	@GetMapping("/{id}")
	public Payment getById(@PathVariable Long id) {
		return service.getPaymentById(id);
	}

	@PutMapping("/{id}")
	public Payment update(@PathVariable Long id, @RequestBody Payment payment) {
		return service.updatePayment(id, payment);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.deletePayment(id);
		return "Payment deleted successfully";
	}
}
