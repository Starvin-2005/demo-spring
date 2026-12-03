package com.Ecommerce.Application.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Application.entity.Order;
import com.Ecommerce.Application.server.OrderService;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

	private final OrderService service;

	public OrderController(OrderService service) {
		this.service = service;
	}

	@PostMapping
	public Order save(@RequestBody Order order) {
		return service.saveOrder(order);
	}

	@GetMapping
	public List<Order> getAll() {
		return service.getAllOrders();
	}

	@GetMapping("/{id}")
	public Order getById(@PathVariable Long id) {
		return service.getOrderById(id);
	}

	@PutMapping("/{id}")
	public Order update(@PathVariable Long id, @RequestBody Order order) {
		return service.updateOrder(id, order);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.deleteOrder(id);
		return "Order deleted successfully";
	}
}
