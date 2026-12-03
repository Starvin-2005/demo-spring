package com.Ecommerce.Application.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Address {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long addressId;

	private String street;
	private String city;
	private String state;
	private String country;
	private String pincode;

	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;
}
