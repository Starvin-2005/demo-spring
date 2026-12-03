package com.Ecommerce.Application.server.impl;

	import java.util.List;
	import org.springframework.stereotype.Service;

import com.Ecommerce.Application.entity.Shipment;
import com.Ecommerce.Application.repository.ShipmentRepository;
import com.Ecommerce.Application.server.ShipmentService;
	
	@Service
	public class ShipmentServiceImpl implements ShipmentService {

	    private final ShipmentRepository repository;

	    public ShipmentServiceImpl(ShipmentRepository repository) {
	        this.repository = repository;
	    }

	    public Shipment saveShipment(Shipment shipment) {
	        return repository.save(shipment);
	    }

	    public List<Shipment> getAllShipments() {
	        return repository.findAll();
	    }

	    public Shipment getShipmentById(Long id) {
	        return repository.findById(id)
	                .orElseThrow(() -> new RuntimeException("Shipment not found"));
	    }

	    public Shipment updateShipment(Long id, Shipment shipment) {
	        Shipment old = getShipmentById(id);

	        old.setTrackingNumber(shipment.getTrackingNumber());
	        old.setShipmentStatus(shipment.getShipmentStatus());
	        old.setShippedDate(shipment.getShippedDate());
	        old.setDeliveredDate(shipment.getDeliveredDate());
	        old.setOrder(shipment.getOrder());

	        return repository.save(old);
	    }

	    public void deleteShipment(Long id) {
	        repository.deleteById(id);
	    }
	}


