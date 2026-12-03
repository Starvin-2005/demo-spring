package com.Ecommerce.Application.server.impl;

import java.util.List;
import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.OrderItem;
import com.Ecommerce.Application.repository.OrderItemRepository;
import com.Ecommerce.Application.server.OrderItemService;

@Service
public class OrderItemServiceImpl implements OrderItemService {

	private final OrderItemRepository repository;

	public OrderItemServiceImpl(OrderItemRepository repository) {
		this.repository = repository;
	}

	public OrderItem saveOrderItem(OrderItem item) {
		return repository.save(item);
	}

	public List<OrderItem> getAllOrderItems() {
		return repository.findAll();
	}

	public OrderItem getOrderItemById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Order item not found"));
	}

	public OrderItem updateOrderItem(Long id, OrderItem item) {
		OrderItem old = getOrderItemById(id);
		old.setQuantity(item.getQuantity());
		old.setPrice(item.getPrice());
		old.setOrder(item.getOrder());
		old.setProduct(item.getProduct());
		return repository.save(old);
	}

	public void deleteOrderItem(Long id) {
		repository.deleteById(id);
	}
}
