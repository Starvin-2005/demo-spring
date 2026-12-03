package com.Ecommerce.Application.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Ecommerce.Application.entity.Address;

import java.util.List;

public interface AddressRepository extends JpaRepository<Address, Long> {

	List<Address> findByUserUserId(Long userId);
}
