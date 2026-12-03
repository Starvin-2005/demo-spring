package com.Ecommerce.Application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Ecommerce.Application.entity.Role;

	public interface RoleRepository extends JpaRepository<Role, Long> {
	}


