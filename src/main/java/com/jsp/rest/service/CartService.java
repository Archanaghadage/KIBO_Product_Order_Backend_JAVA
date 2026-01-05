package com.jsp.rest.service;
import com.kibocommerce.sdk.common.ApiException;
import com.kibocommerce.sdk.common.KiboConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.rest.config.KiboConfig;
import com.kibocommerce.sdk.commerce.api.CartApi;
import com.kibocommerce.sdk.commerce.models.Cart;

@Service
public class CartService {

    private final KiboConfiguration getConfiguration;

	@Autowired
	private KiboConfig kiboConfig;

    CartService(KiboConfiguration getConfiguration) {
        this.getConfiguration = getConfiguration;
    }

	public Cart getOrCreateCart() throws ApiException {
		CartApi api=CartApi.builder().withConfig(kiboConfig.getConfiguration()).build();
		return api.getOrCreateCart();
	}
	
	
}
