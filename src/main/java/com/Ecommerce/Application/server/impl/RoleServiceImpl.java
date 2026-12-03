package com.Ecommerce.Application.server.impl;

import java.util.List;
import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.Role;
import com.Ecommerce.Application.repository.RoleRepository;
import com.Ecommerce.Application.server.RoleService;

@Service
public class RoleServiceImpl implements RoleService {

	private final RoleRepository repository;

	public RoleServiceImpl(RoleRepository repository) {
		this.repository = repository;
	}

	public Role saveRole(Role role) {
		return repository.save(role);
	}

	public List<Role> getAllRoles() {
		return repository.findAll();
	}

	public Role getRoleById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Role not found"));
	}

	public Role updateRole(Long id, Role role) {
		Role old = getRoleById(id);
		old.setRoleName(role.getRoleName());
		return repository.save(old);
	}

	public void deleteRole(Long id) {
		repository.deleteById(id);
	}
}
