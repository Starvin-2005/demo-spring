package com.Ecommerce.Application.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Application.entity.Role;
import com.Ecommerce.Application.server.RoleService;

@RestController
@RequestMapping("/api/roles")
public class RoleController {

	private final RoleService service;

	public RoleController(RoleService service) {
		this.service = service;
	}

	@PostMapping
	public Role saveRole(@RequestBody Role role) {
		return service.saveRole(role);
	}

	@GetMapping
	public List<Role> getAllRoles() {
		return service.getAllRoles();
	}

	@GetMapping("/{id}")
	public Role getRoleById(@PathVariable Long id) {
		return service.getRoleById(id);
	}

	@PutMapping("/{id}")
	public Role updateRole(@PathVariable Long id, @RequestBody Role role) {
		return service.updateRole(id, role);
	}

	@DeleteMapping("/{id}")
	public String deleteRole(@PathVariable Long id) {
		service.deleteRole(id);
		return "Role deleted successfully";
	}
}
