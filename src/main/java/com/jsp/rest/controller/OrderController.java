package com.jsp.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.rest.service.OrderService;
import com.kibocommerce.sdk.commerce.models.Order;
import com.kibocommerce.sdk.commerce.models.OrderAction;
import com.kibocommerce.sdk.commerce.models.OrderCollection;
import com.kibocommerce.sdk.common.ApiException;

@RestController
@RequestMapping("/orders")
public class OrderController {

	@Autowired
	private OrderService orderService;

	@PostMapping
	public ResponseEntity<?> createOrder(@RequestBody Order order) throws ApiException {
		Order createOrder = orderService.createOrder(order);
		return ResponseEntity.ok(createOrder);
	}

	@GetMapping
	public ResponseEntity<?> getOrders() throws ApiException {
		OrderCollection orders = orderService.getOrders();
		return ResponseEntity.ok(orders);
	}

	@GetMapping("/{orderId}")
	public ResponseEntity<?> getOrderById(@PathVariable String orderId) throws ApiException {
			Order order = orderService.getOrderById(orderId);
			return ResponseEntity.ok(order);
	}

	@PostMapping("/action/{orderId}")
	public ResponseEntity<?> performOrderAction(@PathVariable String orderId, @RequestBody OrderAction action)
			throws ApiException {
		Order order = orderService.performOrderAction(orderId, action);
		return ResponseEntity.ok(order);
	}

	@PutMapping("/update/{tenantId}/{orderId}")
	public ResponseEntity<?> updateOrder(@PathVariable String tenantId, @PathVariable String orderId,
			@RequestBody Order order) throws ApiException {
		Order updateOrder = orderService.updateOrder(tenantId, orderId, order);
		return ResponseEntity.ok(updateOrder);
	}

	@DeleteMapping("/delete/{orderId}")
	public ResponseEntity<?> deleteOrder(@PathVariable String orderId) throws ApiException {
		orderService.deleteOrder(orderId);
		return ResponseEntity.ok("Order Deleted successfully");
	}

	@PutMapping("/{orderId}/cancel")
	public ResponseEntity<?> cancleOrder(@PathVariable String orderId) throws ApiException {
		Order order = orderService.cancleOrder(orderId);
		return ResponseEntity.ok(order);

	}
}
