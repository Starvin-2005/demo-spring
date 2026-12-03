package com.Ecommerce.Application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Ecommerce.Application.entity.Shipment;

public interface ShipmentRepository extends JpaRepository<Shipment, Long> {
}
