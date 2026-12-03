package com.Ecommerce.Application.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Application.entity.User;
import com.Ecommerce.Application.server.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

	private final UserService service;

	public UserController(UserService service) {
		this.service = service;
	}

	@PostMapping
	public User saveUser(@RequestBody User user) {
		return service.saveUser(user);
	}

	@GetMapping
	public List<User> getAllUsers() {
		return service.getAllUsers();
	}

	@GetMapping("/{id}")
	public User getUserById(@PathVariable Long id) {
		return service.getUserById(id);
	}

	@PutMapping("/{id}")
	public User updateUser(@PathVariable Long id, @RequestBody User user) {
		return service.updateUser(id, user);
	}

	@DeleteMapping("/{id}")
	public String deleteUser(@PathVariable Long id) {
		service.deleteUser(id);
		return "User deleted successfully";
	}
}
