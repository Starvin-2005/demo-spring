package com.Ecommerce.Application.server;

import java.util.List;

import com.Ecommerce.Application.entity.Payment;

public interface PaymentService {

	Payment savePayment(Payment payment);

	List<Payment> getAllPayments();

	Payment getPaymentById(Long id);

	Payment updatePayment(Long id, Payment payment);

	void deletePayment(Long id);
}
