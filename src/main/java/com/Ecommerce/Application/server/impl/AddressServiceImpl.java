package com.Ecommerce.Application.server.impl;

import java.util.List;
import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.Address;
import com.Ecommerce.Application.repository.AddressRepository;
import com.Ecommerce.Application.server.AddressService;

@Service
public class AddressServiceImpl implements AddressService {

	private final AddressRepository repository;

	public AddressServiceImpl(AddressRepository repository) {
		this.repository = repository;
	}

	public Address saveAddress(Address address) {
		return repository.save(address);
	}

	public List<Address> getAllAddresses() {
		return repository.findAll();
	}

	public Address getAddressById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Address not found"));
	}

	public Address updateAddress(Long id, Address address) {
		Address old = getAddressById(id);

		old.setStreet(address.getStreet());
		old.setCity(address.getCity());
		old.setState(address.getState());
		old.setCountry(address.getCountry());
		old.setPincode(address.getPincode());
		old.setUser(address.getUser());

		return repository.save(old);
	}

	public void deleteAddress(Long id) {
		repository.deleteById(id);
	}
}
