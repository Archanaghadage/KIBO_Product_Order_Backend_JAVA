package com.jsp.rest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.rest.config.KiboConfig;
import com.kibocommerce.sdk.commerce.api.OrderApi;
import com.kibocommerce.sdk.commerce.api.ReturnApi;
import com.kibocommerce.sdk.commerce.models.AutoRefundRequest;
import com.kibocommerce.sdk.commerce.models.ModelReturn;
import com.kibocommerce.sdk.commerce.models.Order;
import com.kibocommerce.sdk.commerce.models.OrderReturnableItemCollection;
import com.kibocommerce.sdk.commerce.models.Payment;
import com.kibocommerce.sdk.commerce.models.PaymentAction;
import com.kibocommerce.sdk.commerce.models.RestockableReturnItem;
import com.kibocommerce.sdk.commerce.models.ReturnAction;
import com.kibocommerce.sdk.commerce.models.ReturnCollection;
import com.kibocommerce.sdk.commerce.models.ReturnItem;
import com.kibocommerce.sdk.commerce.models.ReturnItemCollection;
import com.kibocommerce.sdk.commerce.models.ReturnItemSpecifier;
import com.kibocommerce.sdk.common.ApiException;

@Service
public class OrderReturnService {

	@Autowired
	private KiboConfig kiboConfig;

	public OrderReturnableItemCollection getReturnableItems(String orderId) throws ApiException {
		OrderApi api = OrderApi.builder().withConfig(kiboConfig.getConfiguration()).build();
		return api.getOrderReturnableItems(orderId);
	}

	public ModelReturn createReturn(ModelReturn modelReturn) throws ApiException {
		System.out.println("OrderId: " + modelReturn.getOriginalOrderId());
		ReturnApi api = ReturnApi.builder().withConfig(kiboConfig.getConfiguration()).build();
		return api.createReturn(modelReturn);
	}
	
	public ModelReturn addItemToReturn(String returnId, ReturnItem returnItem) throws ApiException {
		ReturnApi api = ReturnApi.builder().withConfig(kiboConfig.getConfiguration()).build();
		return api.createReturnItem(returnId, returnItem);
	}
		 
	//not using
	public ReturnItem getAvailableReturn(String returnId, String returnItemId ) throws ApiException {
		ReturnApi api = ReturnApi.builder().withConfig(kiboConfig.getConfiguration()).build();
		return api.getReturnItem(returnId, returnItemId);
	}
	
	public ReturnItemCollection getAvailableReturns(String returnId) throws ApiException {
		ReturnApi api = ReturnApi.builder().withConfig(kiboConfig.getConfiguration()).build();
		return api.getReturnItems(returnId);
	}
	
	public ModelReturn autoRefundReturn(String returnId, List<AutoRefundRequest> autoRefundRequest) throws ApiException {
		ReturnApi api = ReturnApi.builder().withConfig(kiboConfig.getConfiguration()).build();
		return api.autoRefund(returnId, autoRefundRequest);
	}

	
	public ReturnCollection perfromActionReturn(ReturnAction action) throws ApiException {
		ReturnApi api = ReturnApi.builder().withConfig(kiboConfig.getConfiguration()).build();
		return api.performReturnActions(action);
	}
	
	public ModelReturn restockItem(String returnId, List<RestockableReturnItem> restockableReturnItem) throws ApiException {
		ReturnApi api = ReturnApi.builder().withConfig(kiboConfig.getConfiguration()).build();
		return api.restockReturnItems(returnId, restockableReturnItem);
	}
	
	
	public Order createReturnShippingOrder(String returnId, List<ReturnItemSpecifier> returnItemSpecifier) throws ApiException {
	    System.out.println("ReturnId: " + returnId);
	    ReturnApi api = ReturnApi.builder().withConfig(kiboConfig.getConfiguration()).build();
	    return api.createReturnShippingOrder(returnId, returnItemSpecifier);
	}
	
	//Payment for checking refund
	//createPaymentAction
	public ModelReturn createPaymentAction(String returnId, PaymentAction paymentAction) throws ApiException {
		ReturnApi api = ReturnApi.builder().withConfig(kiboConfig.getConfiguration()).build();
		return api.createPaymentActionForReturn(returnId, paymentAction);
	}
	
	//perfromPaymentAction
	public ModelReturn performPaymentAction(String returnId, String paymentId, PaymentAction paymentAction) throws ApiException {
		ReturnApi api = ReturnApi.builder().withConfig(kiboConfig.getConfiguration()).build();
		return api.performPaymentActionForReturn(returnId, paymentId, paymentAction);
	}
	
	
	//update The Return 
	public ModelReturn updateReturn(String returnId, ModelReturn modelReturn) throws ApiException {
		ReturnApi api = ReturnApi.builder().withConfig(kiboConfig.getConfiguration()).build();
		return api.updateReturn(returnId, modelReturn);
	}
	 
}
