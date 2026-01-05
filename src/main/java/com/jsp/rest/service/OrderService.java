package com.jsp.rest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.rest.config.KiboConfig;
import com.kibocommerce.sdk.commerce.api.OrderApi;
import com.kibocommerce.sdk.commerce.models.Order;
import com.kibocommerce.sdk.commerce.models.OrderAction;
import com.kibocommerce.sdk.commerce.models.OrderCollection;
import com.kibocommerce.sdk.common.ApiException;

@Service
public class OrderService {
	@Autowired
	KiboConfig config;

	public OrderCollection getOrders() throws ApiException {
		OrderApi api = OrderApi.builder().withConfig(config.getConfiguration()).build();
		return api.getOrders(null, null, null, null, null, null, null, null, null);
	}

	public Order createOrder(String cartId, String quoteId, Order order) throws ApiException {
		OrderApi api = OrderApi.builder().withConfig(config.getConfiguration()).build();
		return api.createOrder(cartId, quoteId, order);
	}

	public Order performOrderAction(String orderId, OrderAction orderAction) throws ApiException {
		OrderApi api = OrderApi.builder().withConfig(config.getConfiguration()).build();
		return api.performOrderAction(orderId, orderAction);
	}

	public Order getOrderById(String orderId) throws ApiException {
		OrderApi api = OrderApi.builder().withConfig(config.getConfiguration()).build();
		return api.getOrder(orderId, null, null, null);
	}

	public Order updateOrder(String tenantId, String orderId, Order order) throws ApiException {
		OrderApi api = OrderApi.builder().withConfig(config.getConfiguration()).build();

		return api.updateOrder(orderId, "ApplyAndCommit", null, order);
	}
	
	public void deleteOrder(String orderId)throws ApiException{
		OrderApi api=OrderApi.builder().withConfig(config.getConfiguration()).build();
		 api.deleteOrderDraft(orderId, null);
	}

	public Order cancleOrder(String orderId) throws ApiException {
		OrderApi api = OrderApi.builder().withConfig(config.getConfiguration()).build();
		OrderAction action = new OrderAction();
		action.setActionName("AbandonOrder");
		return api.performOrderAction(orderId, action);
	}
}
