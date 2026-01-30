package com.jsp.rest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.rest.config.KiboConfig;
import com.kibocommerce.sdk.commerce.api.OrderApi;
import com.kibocommerce.sdk.commerce.models.Order;
import com.kibocommerce.sdk.commerce.models.Payment;
import com.kibocommerce.sdk.commerce.models.PaymentAction;
import com.kibocommerce.sdk.commerce.models.PaymentCollection;
import com.kibocommerce.sdk.common.ApiException;

@Service
public class PaymentService {

	@Autowired
	private KiboConfig config;

	// create payment for Specific Order
	public Order createPayment(String orderId, PaymentAction payment) throws ApiException {
		OrderApi orderApi = OrderApi.builder().
				withConfig(config.getConfiguration()).
				build();
		return orderApi.createPaymentAction(orderId, payment);
	}

	// Payment Action Set
	public Order setPaymentAction(String orderId, String paymentId, PaymentAction action) throws ApiException {
		OrderApi orderApi = OrderApi.builder().
				withConfig(config.getConfiguration()).
				build();
		return orderApi.performPaymentAction(orderId, paymentId, action);
	}

	public List<String> getAvailablePaymentActions(String orderId, String paymentId) throws ApiException {
		OrderApi orderApi = OrderApi.builder().
				withConfig(config.getConfiguration()).
				build();
		return orderApi.getAvailablePaymentActions(orderId, paymentId);
	}

	public Payment getPayment(String orderId, String paymentId) throws ApiException {
		OrderApi orderApi = OrderApi.builder().
				withConfig(config.getConfiguration()).
				build();
		return orderApi.getPayment(orderId, paymentId);
	}

	public PaymentCollection getPayments(String orderId) throws ApiException {
		OrderApi orderApi = OrderApi.builder().
				withConfig(config.getConfiguration()).
				build();
		return orderApi.getPayments(orderId);
	}
	
	
}
