package com.Ecommerce.Application.server.impl;

import java.util.List;
import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.PaymentMethod;
import com.Ecommerce.Application.repository.PaymentMethodRepository;
import com.Ecommerce.Application.server.PaymentMethodService;

@Service
public class PaymentMethodServiceImpl implements PaymentMethodService {

	private final PaymentMethodRepository repository;

	public PaymentMethodServiceImpl(PaymentMethodRepository repository) {
		this.repository = repository;
	}

	public PaymentMethod savePaymentMethod(PaymentMethod method) {
		return repository.save(method);
	}

	public List<PaymentMethod> getAllPaymentMethods() {
		return repository.findAll();
	}

	public PaymentMethod getPaymentMethodById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Payment method not found"));
	}

	public PaymentMethod updatePaymentMethod(Long id, PaymentMethod method) {
		PaymentMethod old = getPaymentMethodById(id);
		old.setMethodName(method.getMethodName());
		return repository.save(old);
	}

	public void deletePaymentMethod(Long id) {
		repository.deleteById(id);
	}
}
