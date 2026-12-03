package com.Ecommerce.Application.server.impl;

import java.util.List;
import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.Payment;
import com.Ecommerce.Application.repository.PaymentRepository;
import com.Ecommerce.Application.server.PaymentService;

@Service
public class PaymentServiceImpl implements PaymentService {

	private final PaymentRepository repository;

	public PaymentServiceImpl(PaymentRepository repository) {
		this.repository = repository;
	}

	public Payment savePayment(Payment payment) {
		return repository.save(payment);
	}

	public List<Payment> getAllPayments() {
		return repository.findAll();
	}

	public Payment getPaymentById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Payment not found"));
	}

	public Payment updatePayment(Long id, Payment payment) {
		Payment old = getPaymentById(id);

		old.setPaymentStatus(payment.getPaymentStatus());
		old.setTransactionId(payment.getTransactionId());
		old.setAmount(payment.getAmount());
		old.setPaymentDate(payment.getPaymentDate());
		old.setPaymentMethod(payment.getPaymentMethod());
		old.setOrder(payment.getOrder());

		return repository.save(old);
	}

	public void deletePayment(Long id) {
		repository.deleteById(id);
	}
}
