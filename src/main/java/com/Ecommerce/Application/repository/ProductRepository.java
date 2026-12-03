package com.Ecommerce.Application.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.Ecommerce.Application.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByNameContainingIgnoreCase(String name);

    List<Product> findByCategory(String category);
}