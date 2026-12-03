package com.Ecommerce.Application.server.impl;

import java.util.List;
import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.Category;
import com.Ecommerce.Application.repository.CategoryRepository;
import com.Ecommerce.Application.server.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService {

	private final CategoryRepository repository;

	public CategoryServiceImpl(CategoryRepository repository) {
		this.repository = repository;
	}

	public Category saveCategory(Category category) {
		return repository.save(category);
	}

	public List<Category> getAllCategories() {
		return repository.findAll();
	}

	public Category getCategoryById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
	}

	public Category updateCategory(Long id, Category category) {
		Category old = getCategoryById(id);
		old.setCategoryName(category.getCategoryName());
		old.setDescription(category.getDescription());
		return repository.save(old);
	}

	public void deleteCategory(Long id) {
		repository.deleteById(id);
	}
}
