package com.Ecommerce.Application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Ecommerce.Application.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
