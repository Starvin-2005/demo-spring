package com.Ecommerce.Application.entity;

	import jakarta.persistence.*;
	import lombok.Getter;
	import lombok.Setter;
	import lombok.NoArgsConstructor;

	import java.math.BigDecimal;
	import java.time.LocalDateTime;

	@Entity
	@Getter
	@Setter
	@NoArgsConstructor
	@Table(name = "orders")
	public class Order {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long orderId;

	    private LocalDateTime orderDate;

	    private BigDecimal totalAmount;

	    private String orderStatus;

	    @ManyToOne
	    @JoinColumn(name = "user_id")
	    private User user;

	    @ManyToOne
	    @JoinColumn(name = "address_id")
	    private Address address;

	    @ManyToOne
	    @JoinColumn(name = "coupon_id")
	    private Coupon coupon;
	}


