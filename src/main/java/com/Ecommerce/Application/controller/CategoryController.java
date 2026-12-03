package com.Ecommerce.Application.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Application.entity.Category;
import com.Ecommerce.Application.server.CategoryService;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

	private final CategoryService service;

	public CategoryController(CategoryService service) {
		this.service = service;
	}

	@PostMapping
	public Category saveCategory(@RequestBody Category category) {
		return service.saveCategory(category);
	}

	@GetMapping
	public List<Category> getAllCategories() {
		return service.getAllCategories();
	}

	@GetMapping("/{id}")
	public Category getCategoryById(@PathVariable Long id) {
		return service.getCategoryById(id);
	}

	@PutMapping("/{id}")
	public Category updateCategory(@PathVariable Long id, @RequestBody Category category) {
		return service.updateCategory(id, category);
	}

	@DeleteMapping("/{id}")
	public String deleteCategory(@PathVariable Long id) {
		service.deleteCategory(id);
		return "Category deleted successfully";
	}
}
