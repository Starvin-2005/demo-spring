package com.Ecommerce.Application.server;

import java.util.List;

import com.Ecommerce.Application.entity.Address;

public interface AddressService {

	Address saveAddress(Address address);

	List<Address> getAllAddresses();

	Address getAddressById(Long id);

	Address updateAddress(Long id, Address address);

	void deleteAddress(Long id);
}
