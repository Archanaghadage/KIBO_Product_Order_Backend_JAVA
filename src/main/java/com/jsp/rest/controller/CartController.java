package com.jsp.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.rest.service.CartService;
import com.kibocommerce.sdk.commerce.models.Cart;
import com.kibocommerce.sdk.common.ApiException;

@RestController
@RequestMapping("/cart")
public class CartController {

    private final OrderController orderController;

	@Autowired
	private CartService cartService;

    CartController(OrderController orderController) {
        this.orderController = orderController;
    }
	
	@GetMapping
	public ResponseEntity<?> getOrCreateCart(){
		try {
			Cart cart=cartService.getOrCreateCart();
			return ResponseEntity.ok(cart);
		} catch (ApiException e) {
			System.out.println("Message"+e.getMessage());
			return ResponseEntity.status(e.getCode()).body(e.getMessage());
		}
	}
}
