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

	@Autowired
	private CartService cartService;

	@GetMapping
	public ResponseEntity<?> getOrCreateCart() throws ApiException {
			Cart cart = cartService.getOrCreateCart();
			return ResponseEntity.ok(cart);
	}
}
