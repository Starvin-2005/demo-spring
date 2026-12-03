package com.Ecommerce.Application.server.impl;

import java.util.List;
import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.Product;
import com.Ecommerce.Application.repository.ProductRepository;
import com.Ecommerce.Application.server.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

	private final ProductRepository repository;

	public ProductServiceImpl(ProductRepository repository) {
		this.repository = repository;
	}

	public Product saveProduct(Product product) {
		return repository.save(product);
	}

	public List<Product> getAllProducts() {
		return repository.findAll();
	}

	public Product getProductById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Product not found"));
	}

	public Product updateProduct(Long id, Product product) {
		Product old = getProductById(id);

		old.setName(product.getName());
		old.setDescription(product.getDescription());
		old.setPrice(product.getPrice());
		old.setStockQuantity(product.getStockQuantity());
		old.setBrand(product.getBrand());
		old.setCategory(product.getCategory());

		return repository.save(old);
	}

	public void deleteProduct(Long id) {
		repository.deleteById(id);
	}
}
