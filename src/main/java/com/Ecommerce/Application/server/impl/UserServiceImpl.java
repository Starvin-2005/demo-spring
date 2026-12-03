package com.Ecommerce.Application.server.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.User;
import com.Ecommerce.Application.repository.UserRepository;
import com.Ecommerce.Application.server.UserService;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;

	public UserServiceImpl(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public User saveUser(User user) {
		return userRepository.save(user);
	}

	@Override
	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	@Override
	public User getUserById(Long id) {
		return userRepository.findById(id).orElse(null);
	}

	@Override
	public User updateUser(Long id, User user) {
		User existing = userRepository.findById(id).orElse(null);
		if (existing == null) {
			return null;
		}
		existing.setName(user.getName());
		existing.setEmail(user.getEmail());
		existing.setPassword(user.getPassword());
		existing.setPhoneNumber(user.getPhoneNumber());
		existing.setRole(user.getRole());
		return userRepository.save(existing);
	}

	@Override
	public void deleteUser(Long id) {
		userRepository.deleteById(id);
	}
}
