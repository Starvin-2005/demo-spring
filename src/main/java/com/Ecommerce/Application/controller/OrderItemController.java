package com.Ecommerce.Application.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Application.entity.OrderItem;
import com.Ecommerce.Application.server.OrderItemService;

@RestController
@RequestMapping("/api/order-items")
public class OrderItemController {

	private final OrderItemService service;

	public OrderItemController(OrderItemService service) {
		this.service = service;
	}

	@PostMapping
	public OrderItem save(@RequestBody OrderItem item) {
		return service.saveOrderItem(item);
	}

	@GetMapping
	public List<OrderItem> getAll() {
		return service.getAllOrderItems();
	}

	@GetMapping("/{id}")
	public OrderItem getById(@PathVariable Long id) {
		return service.getOrderItemById(id);
	}

	@PutMapping("/{id}")
	public OrderItem update(@PathVariable Long id, @RequestBody OrderItem item) {
		return service.updateOrderItem(id, item);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.deleteOrderItem(id);
		return "Order item deleted successfully";
	}
}
