package com.Ecommerce.Application.server;

import java.util.List;

import com.Ecommerce.Application.entity.Order;

public interface OrderService {

	Order saveOrder(Order order);

	List<Order> getAllOrders();

	Order getOrderById(Long id);

	Order updateOrder(Long id, Order order);

	void deleteOrder(Long id);
}
