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

import com.jsp.rest.service.PaymentService;
import com.kibocommerce.sdk.commerce.models.Order;
import com.kibocommerce.sdk.commerce.models.Payment;
import com.kibocommerce.sdk.commerce.models.PaymentAction;
import com.kibocommerce.sdk.commerce.models.PaymentCollection;
import com.kibocommerce.sdk.common.ApiException;

@RestController
@RequestMapping("/payment")
public class PaymentController {

	// sandbox
	// main & system
	// dev and sandbox difference
	// site and catalog organization

	@Autowired
	private PaymentService paymentService;

	@PostMapping("/{orderId}")
	public ResponseEntity<?> createPaymentAction(@PathVariable String orderId, @RequestBody PaymentAction paymentAction)
			throws ApiException {

		Order order = paymentService.createPayment(orderId, paymentAction);
		return ResponseEntity.ok(order);
	}

	@PostMapping("/{orderId}/payments/{paymentId}/actions")
	public ResponseEntity<?> setPaymentOrderAction(@PathVariable String orderId, @PathVariable String paymentId,
			@RequestBody PaymentAction paymentAction) throws ApiException {

		Order order = paymentService.setPaymentAction(orderId, paymentId, paymentAction);
		return ResponseEntity.ok(order);

	}

//	[
//	    "CapturePayment",
//	    "DeclinePayment",
//	    "VoidPayment"
//	]  Getting these 3 payment Actions But when I tried to do the CapturePayment it shows like need to be the 
//		Check status no, and need to be have the shipment 

	@GetMapping("/action/{paymentId}/order/{orderId}")
	public ResponseEntity<?> getAvailablePaymentActions(@PathVariable String orderId, @PathVariable String paymentId)
			throws ApiException {

		List<String> actions = paymentService.getAvailablePaymentActions(orderId, paymentId);
		return ResponseEntity.ok(actions);

	}

	// Getting Payment by ID
	@GetMapping("/{orderId}/payment/{paymentId}")
	public ResponseEntity<?> getPaymentById(@PathVariable String orderId, @PathVariable String paymentId)
			throws ApiException {

		if (paymentId == null) {
			PaymentCollection payments = paymentService.getPayments(orderId);
			return ResponseEntity.ok(payments);
		}
		Payment payment = paymentService.getPayment(orderId, paymentId);
		return ResponseEntity.ok(payment);

	}

	@GetMapping("/{orderId}")
	public ResponseEntity<?> getPayment(@PathVariable String orderId) throws ApiException {

		PaymentCollection payments = paymentService.getPayments(orderId);
		return ResponseEntity.ok(payments);

	}

}
