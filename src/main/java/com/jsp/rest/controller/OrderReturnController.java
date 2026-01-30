package com.jsp.rest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.rest.service.OrderReturnService;
import com.kibocommerce.sdk.commerce.models.AutoRefundRequest;
import com.kibocommerce.sdk.commerce.models.ModelReturn;
import com.kibocommerce.sdk.commerce.models.Order;
import com.kibocommerce.sdk.commerce.models.OrderReturnableItemCollection;
import com.kibocommerce.sdk.commerce.models.ReturnAction;
import com.kibocommerce.sdk.commerce.models.ReturnCollection;
import com.kibocommerce.sdk.commerce.models.ReturnItem;
import com.kibocommerce.sdk.commerce.models.ReturnItemCollection;
import com.kibocommerce.sdk.commerce.models.ReturnItemSpecifier;
import com.kibocommerce.sdk.common.ApiException;

@RestController
@RequestMapping("/return")
public class OrderReturnController {

	@Autowired
	private OrderReturnService returnService;

	@GetMapping("/{orderId}/returnable-items")
	public ResponseEntity<?> getReturnableItems(@PathVariable String orderId) throws ApiException {
		OrderReturnableItemCollection response = returnService.getReturnableItems(orderId);
		return ResponseEntity.ok(response);

	}

	@PostMapping
	public ResponseEntity<?> createReturn(@RequestBody ModelReturn modelReturn) throws ApiException {
		System.out.println("Return Items: " + modelReturn.getItems());
		ModelReturn createdReturn = returnService.createReturn(modelReturn);
		System.out.println(createdReturn);
		return ResponseEntity.ok(createdReturn);
	}

	@PostMapping("/{returnId}/addItem")
	public ResponseEntity<?> addItemToReturn(@PathVariable String returnId, @RequestBody ReturnItem returnItem)
			throws ApiException {
		ModelReturn addItemToReturn = returnService.addItemToReturn(returnId, returnItem);
		return ResponseEntity.ok(addItemToReturn);

	}

	@GetMapping("/{returnId}/items/{returnItemId}")
	public ResponseEntity<?> getReturnItem(@PathVariable String returnId, @PathVariable String returnItemId)
			throws ApiException {

		ReturnItem returnItem = returnService.getAvailableReturn(returnId, returnItemId);
		return ResponseEntity.ok(returnItem);
	}

	@GetMapping("/{returnId}/items")
	public ResponseEntity<?> getReturnItems(@PathVariable String returnId) throws ApiException {

		ReturnItemCollection returnItem = returnService.getAvailableReturns(returnId);
		return ResponseEntity.ok(returnItem);
	}

	@PostMapping("/{ReturnId}/autorefund")
	public ResponseEntity<?> autoRefundReturn(@PathVariable String ReturnId,
			@RequestBody List<AutoRefundRequest> autoRefundRequest) throws ApiException {
		ModelReturn result = returnService.autoRefundReturn(ReturnId, autoRefundRequest);
		return ResponseEntity.ok(result);
	}

	@PostMapping("/{ReturnId}/action")
	public ResponseEntity<?> perfromAction(@PathVariable String ReturnId, @RequestBody ReturnAction action)
			throws ApiException {
		ReturnCollection returnAction = returnService.perfromActionReturn(ReturnId, action);
		return ResponseEntity.ok(returnAction);

	}

	@PostMapping("/{ReturnId}/ship")
	public ResponseEntity<?> createReturnShippingOrder(@PathVariable String ReturnId,
			@RequestBody List<ReturnItemSpecifier> returnItemSpecifier) throws ApiException {
		Order createReturn = returnService.createReturnShippingOrder(ReturnId, returnItemSpecifier);
		return ResponseEntity.ok(createReturn);
	}

}
