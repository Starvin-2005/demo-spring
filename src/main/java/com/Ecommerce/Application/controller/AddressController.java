package com.Ecommerce.Application.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Application.entity.Address;
import com.Ecommerce.Application.server.AddressService;

@RestController
@RequestMapping("/api/addresses")
public class AddressController {

	private final AddressService service;

	public AddressController(AddressService service) {
		this.service = service;
	}

	@PostMapping
	public Address saveAddress(@RequestBody Address address) {
		return service.saveAddress(address);
	}

	@GetMapping
	public List<Address> getAllAddresses() {
		return service.getAllAddresses();
	}

	@GetMapping("/{id}")
	public Address getAddressById(@PathVariable Long id) {
		return service.getAddressById(id);
	}

	@PutMapping("/{id}")
	public Address updateAddress(@PathVariable Long id, @RequestBody Address address) {
		return service.updateAddress(id, address);
	}

	@DeleteMapping("/{id}")
	public String deleteAddress(@PathVariable Long id) {
		service.deleteAddress(id);
		return "Address deleted successfully";
	}
}
