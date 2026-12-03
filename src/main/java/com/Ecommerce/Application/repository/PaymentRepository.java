package com.Ecommerce.Application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Ecommerce.Application.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
