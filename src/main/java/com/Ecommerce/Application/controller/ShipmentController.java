package com.Ecommerce.Application.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import com.Ecommerce.Application.entity.Shipment;
import com.Ecommerce.Application.server.ShipmentService;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {

	private final ShipmentService service;

	public ShipmentController(ShipmentService service) {
		this.service = service;
	}

	@PostMapping
	public Shipment save(@RequestBody Shipment shipment) {
		return service.saveShipment(shipment);
	}

	@GetMapping
	public List<Shipment> getAll() {
		return service.getAllShipments();
	}

	@GetMapping("/{id}")
	public Shipment getById(@PathVariable Long id) {
		return service.getShipmentById(id);
	}

	@PutMapping("/{id}")
	public Shipment update(@PathVariable Long id, @RequestBody Shipment shipment) {
		return service.updateShipment(id, shipment);
	}

	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
		service.deleteShipment(id);
		return "Shipment deleted successfully";
	}
}
