package com.Ecommerce.Application.server;

import java.util.List;

import com.Ecommerce.Application.entity.OrderItem;

public interface OrderItemService {

	OrderItem saveOrderItem(OrderItem item);

	List<OrderItem> getAllOrderItems();

	OrderItem getOrderItemById(Long id);

	OrderItem updateOrderItem(Long id, OrderItem item);

	void deleteOrderItem(Long id);
}
