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
	public class Payment {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long paymentId;

	    private String paymentStatus;

	    private String transactionId;

	    private BigDecimal amount;

	    private LocalDateTime paymentDate;

	    @ManyToOne
	    @JoinColumn(name = "payment_method_id")
	    private PaymentMethod paymentMethod;

	    @OneToOne
	    @JoinColumn(name = "order_id")
	    private Order order;
	}


