package com.Ecommerce.Application.server.impl;
import java.util.List;
import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.Order;
import com.Ecommerce.Application.server.OrderService;
import com.Ecommerce.Application.repository.OrderRepository;

@Service
public class OrderServiceImpl implements OrderService {

	private final OrderRepository repository;

	public OrderServiceImpl(OrderRepository repository) {
		this.repository = repository;
	}

	public Order saveOrder(Order order) {
		return repository.save(order);
	}

	public List<Order> getAllOrders() {
		return repository.findAll();
	}

	public Order getOrderById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Order not found"));
	}

	public Order updateOrder(Long id, Order order) {
		Order old = getOrderById(id);
		old.setOrderDate(order.getOrderDate());
		old.setTotalAmount(order.getTotalAmount());
		old.setOrderStatus(order.getOrderStatus());
		old.setUser(order.getUser());
		old.setAddress(order.getAddress());
		old.setCoupon(order.getCoupon());
		return repository.save(old);
	}

	public void deleteOrder(Long id) {
		repository.deleteById(id);
	}
}
