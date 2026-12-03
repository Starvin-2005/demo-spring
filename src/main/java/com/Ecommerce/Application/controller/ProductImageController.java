package com.Ecommerce.Application.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Application.entity.ProductImage;
import com.Ecommerce.Application.server.ProductImageService;

@RestController
@RequestMapping("/api/product-images")
public class ProductImageController {

	private final ProductImageService service;

	public ProductImageController(ProductImageService service) {
		this.service = service;
	}

	@PostMapping
	public ProductImage save(@RequestBody ProductImage image) {
		return service.saveProductImage(image);
	}

	@GetMapping
	public List<ProductImage> getAll() {
		return service.getAllProductImages();
	}

	@GetMapping("/{id}")
	public ProductImage getById(@PathVariable Long id) {
		return service.getProductImageById(id);
	}

	@PutMapping("/{id}")
	public ProductImage update(@PathVariable Long id, @RequestBody ProductImage image) {
		return service.updateProductImage(id, image);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.deleteProductImage(id);
		return "Product image deleted successfully";
	}
}
