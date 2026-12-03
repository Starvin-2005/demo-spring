package com.Ecommerce.Application.server;

import java.util.List;

import com.Ecommerce.Application.entity.PaymentMethod;

public interface PaymentMethodService {

	PaymentMethod savePaymentMethod(PaymentMethod method);

	List<PaymentMethod> getAllPaymentMethods();

	PaymentMethod getPaymentMethodById(Long id);

	PaymentMethod updatePaymentMethod(Long id, PaymentMethod method);

	void deletePaymentMethod(Long id);
}
