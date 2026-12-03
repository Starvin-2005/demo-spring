package com.Ecommerce.Application.server;

import java.util.List;

import com.Ecommerce.Application.entity.Role;

public interface RoleService {

	Role saveRole(Role role);

	List<Role> getAllRoles();

	Role getRoleById(Long id);

	Role updateRole(Long id, Role role);

	void deleteRole(Long id);
}
