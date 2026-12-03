package com.Ecommerce.Application.server.impl;

import java.util.List;
import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.ProductImage;
import com.Ecommerce.Application.repository.ProductImageRepository;
import com.Ecommerce.Application.server.ProductImageService;

@Service
public class ProductImageServiceImpl implements ProductImageService {

	private final ProductImageRepository repository;

	public ProductImageServiceImpl(ProductImageRepository repository) {
		this.repository = repository;
	}

	public ProductImage saveProductImage(ProductImage image) {
		return repository.save(image);
	}

	public List<ProductImage> getAllProductImages() {
		return repository.findAll();
	}

	public ProductImage getProductImageById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Image not found"));
	}

	public ProductImage updateProductImage(Long id, ProductImage image) {
		ProductImage old = getProductImageById(id);
		old.setImageUrl(image.getImageUrl());
		old.setProduct(image.getProduct());
		return repository.save(old);
	}

	public void deleteProductImage(Long id) {
		repository.deleteById(id);
	}
}
