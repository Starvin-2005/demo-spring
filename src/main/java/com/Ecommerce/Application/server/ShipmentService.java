package com.Ecommerce.Application.server;

import java.util.List;

import com.Ecommerce.Application.entity.Shipment;

public interface ShipmentService {

	Shipment saveShipment(Shipment shipment);

	List<Shipment> getAllShipments();

	Shipment getShipmentById(Long id);

	Shipment updateShipment(Long id, Shipment shipment);

	void deleteShipment(Long id);
}
