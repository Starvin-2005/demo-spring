package com.Ecommerce.Application.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class WishlistItem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long wishlistItemId;

	@ManyToOne
	@JoinColumn(name = "wishlist_id")
	private Wishlist wishlist;

	@ManyToOne
	@JoinColumn(name = "product_id")
	private Product product;
}
