package com.jsp.rest.service;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.rest.config.KiboConfig;
import com.kibocommerce.sdk.common.ApiException;
import com.kibocommerce.sdk.fulfillment.api.ShipmentApi;
import com.kibocommerce.sdk.fulfillment.api.ShipmentPackagesApi;
import com.kibocommerce.sdk.fulfillment.models.EntityModelOfShipment;
import com.kibocommerce.sdk.fulfillment.models.FulfillmentPackage;
import com.kibocommerce.sdk.fulfillment.models.FulfillmentShipment;
import com.kibocommerce.sdk.fulfillment.models.TaskComplete;

@Service
public class ShipmentService {

	@Autowired
	private KiboConfig config;
	
	public EntityModelOfShipment fulfillShipment(Integer shipmentNo) throws ApiException {
		ShipmentApi api = ShipmentApi.builder().withConfig(config.getConfiguration()).build();
		return api.fulfillShipmentUsingPUT(shipmentNo, null);
	}
	
	public EntityModelOfShipment getShiment(Integer shipmentNo) throws ApiException {
		ShipmentApi api = ShipmentApi.builder().withConfig(config.getConfiguration()).build();
		return api.getShipmentUsingGET(shipmentNo);
	}
	
	public EntityModelOfShipment executeUsingPUT(Integer shipmentNumber, String taskName, String ifMatch, TaskComplete taskComplete) throws ApiException {
    	ShipmentApi api=ShipmentApi.builder().withConfig(config.getConfiguration()).build();
    	return api.executeUsingPUT(shipmentNumber, taskName, ifMatch, taskComplete);
    }
	
	public EntityModelOfShipment createPackageShipment(Integer shipmentNumber, String ifMatch, List<FulfillmentPackage> fulfillmentPackage) throws ApiException {
    	ShipmentPackagesApi api=ShipmentPackagesApi.builder().withConfig(config.getConfiguration()).build();
    	return api.newPackagesUsingPOST(shipmentNumber, ifMatch, fulfillmentPackage);
    }
	
	
	
//	public EntityModelOfShipment createPackageShipment(Integer shipmentNumber, String taskName, String ifMatch, TaskComplete taskComplete) throws ApiException {
//    	ShipmentApi api=ShipmentApi.builder().withConfig(config.getConfiguration()).build();
//    	return api.shipment(shipmentNumber, taskName, ifMatch, taskComplete);
//    }
	
	//Just for check 1
//	public EntityModelOfShipment addShipment(FulfillmentShipment fulfillmentShipment) throws ApiException {
//		ShipmentApi api = ShipmentApi.builder().withConfig(config.getConfiguration()).build();
//		return api.newShipmentUsingPOST(fulfillmentShipment);
//	}
	//Just for check 2
	
}
