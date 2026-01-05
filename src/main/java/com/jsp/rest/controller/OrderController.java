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
import org.springframework.web.bind.annotation.RequestParam;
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
	public ResponseEntity<?> createOrder(@RequestParam(required = false) String cartId,
			@RequestParam(required = false) String quoteId, @RequestBody Order order) {
		try {
			Order createOrder = orderService.createOrder(cartId, quoteId, order);
			return ResponseEntity.ok(createOrder);
		} catch (ApiException e) {
			return ResponseEntity.status(e.getCode()).body(e.getMessage());
		}

	}

	@GetMapping
	public ResponseEntity<?> getOrders() {
		try {
			OrderCollection orders = orderService.getOrders();
			return ResponseEntity.ok(orders);
		} catch (ApiException e) {
			return ResponseEntity.status(e.getCode()).body(e.getMessage());
		}
	}

	@GetMapping("/{orderId}")
	public ResponseEntity<?> getOrderById(@PathVariable String orderId) {
		try {
			Order order = orderService.getOrderById(orderId);
			return ResponseEntity.ok(order);
		} catch (ApiException e) {
			return ResponseEntity.status(e.getCode()).body(e.getMessage());
		}
	}

	@PostMapping("/action/{orderId}")
	public ResponseEntity<?> performOrderAction(@PathVariable String orderId, @RequestBody OrderAction action) {
		try {
			Order order = orderService.performOrderAction(orderId, action);
			return ResponseEntity.ok(order);
		} catch (ApiException e) {
			return ResponseEntity.status(e.getCode()).body(e.getMessage());
		}
	}

	@PutMapping("/update/{tenantId}/{orderId}")
	public ResponseEntity<?> updateOrder(@PathVariable String tenantId,@PathVariable String orderId, @RequestBody Order order) {
		try {
			Order updateOrder = orderService.updateOrder(tenantId, orderId, order);
			return ResponseEntity.ok(updateOrder);
		} catch (ApiException e) {
			return ResponseEntity.status(e.getCode()).body(e.getMessage());
		}
	}
	
	@DeleteMapping("/delete/{orderId}")
	public ResponseEntity<?> deleteOrder(@PathVariable String orderId) {
		try {
			orderService.deleteOrder(orderId);
			return ResponseEntity.ok("Order Deleted");
		} catch (ApiException e) {
			return ResponseEntity.status(e.getCode()).body(e.getMessage());
		}
	}

	@DeleteMapping("/{orderId}/cancel")
	public ResponseEntity<?> cancleOrder(@PathVariable String orderId) {
		try {
			Order order = orderService.cancleOrder(orderId);
			return ResponseEntity.ok(order);
		} catch (ApiException e) {
			return ResponseEntity.status(e.getCode()).body(e.getMessage());
		}
	}
}
