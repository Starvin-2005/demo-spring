package com.Ecommerce.Application.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Shipment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long shipmentId;

	private String trackingNumber;

	private String shipmentStatus;

	private LocalDateTime shippedDate;

	private LocalDateTime deliveredDate;

	@OneToOne
	@JoinColumn(name = "order_id")
	private Order order;
}
