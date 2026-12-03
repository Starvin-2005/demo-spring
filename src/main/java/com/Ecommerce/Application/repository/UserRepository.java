package com.Ecommerce.Application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Ecommerce.Application.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	User findByEmail(String email);

	boolean existsByEmail(String email);
}
