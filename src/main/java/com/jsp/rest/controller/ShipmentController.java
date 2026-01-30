package com.jsp.rest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.rest.service.ShipmentService;
import com.kibocommerce.sdk.common.ApiException;
import com.kibocommerce.sdk.fulfillment.models.EntityModelOfShipment;
import com.kibocommerce.sdk.fulfillment.models.FulfillmentPackage;
import com.kibocommerce.sdk.fulfillment.models.FulfillmentShipment;
import com.kibocommerce.sdk.fulfillment.models.TaskComplete;

@RestController
@RequestMapping("/fulfill")
public class ShipmentController {

	@Autowired
	private ShipmentService shipmentService;

	@PutMapping("/shipment/{shipmentNo}")
	public ResponseEntity<?> fulfillShipment(@PathVariable Integer shipmentNo) throws ApiException {

		EntityModelOfShipment shipment = shipmentService.fulfillShipment(shipmentNo);
		return ResponseEntity.ok(shipment);

	}

	// get all Shipment
	@GetMapping("/shipment/{shipmentNo}")
	public ResponseEntity<?> getShipment(@PathVariable Integer shipmentNo) throws ApiException {
		EntityModelOfShipment shipment = shipmentService.getShiment(shipmentNo);
		return ResponseEntity.ok(shipment);
	}

	// Accept Shipment
	@PutMapping("/shipment/{shipmentNumber}/tasks/{taskName}/completed")
	public ResponseEntity<?> executeTaskUsingPUT(@PathVariable Integer shipmentNumber, @PathVariable String taskName,
			@RequestParam(required = false) String ifMatch, @RequestBody TaskComplete taskComplete)
			throws ApiException {

		EntityModelOfShipment shipment = shipmentService.executeUsingPUT(shipmentNumber, taskName, ifMatch,
				taskComplete);
		return ResponseEntity.ok(shipment);
	}

	// Create Package For Direct Ship and Delivery
	@PostMapping("/shipment/{shipmentNumber}/packages/bulk")
	public ResponseEntity<?> createPackages(@PathVariable Integer shipmentNumber,@RequestParam(required = false) String ifMatch, @RequestBody List<FulfillmentPackage> fulfillmentPackage ) throws ApiException {
		EntityModelOfShipment shipment = shipmentService.createPackageShipment(shipmentNumber, ifMatch, fulfillmentPackage);
		return ResponseEntity.ok(shipment);

	}
	
	
	
//	 To create new shipment
//	@PostMapping("/shipment")
//	public ResponseEntity<?> addShipment(@RequestBody FulfillmentShipment fulfillmentShipment) throws ApiException {
//		EntityModelOfShipment Addfulfillment = shipmentService.addShipment(fulfillmentShipment);
//		return ResponseEntity.ok(Addfulfillment);
//	}

}
