package com.Ecommerce.Application.server;

import java.util.List;

import com.Ecommerce.Application.entity.User;

public interface UserService {

	User saveUser(User user);

	List<User> getAllUsers();

	User getUserById(Long id);

	User updateUser(Long id, User user);

	void deleteUser(Long id);
}
