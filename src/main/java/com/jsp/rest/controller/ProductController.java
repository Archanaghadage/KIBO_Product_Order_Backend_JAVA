package com.jsp.rest.controller;

import java.util.List;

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

import com.jsp.rest.service.ProductService;
import com.kibocommerce.sdk.catalogadministration.models.CatalogAdminsProduct;
import com.kibocommerce.sdk.catalogadministration.models.CatalogAdminsProductCollection;
import com.kibocommerce.sdk.catalogadministration.models.ProductVariation;
import com.kibocommerce.sdk.catalogadministration.models.ProductVariationCollection;
import com.kibocommerce.sdk.catalogadministration.models.ProductVariationPagedCollection;
import com.kibocommerce.sdk.common.ApiException;

@RestController
@RequestMapping("/products")
public class ProductController {

	@Autowired
	private ProductService productService;

	@GetMapping
	public ResponseEntity<?> getAllProducts() throws ApiException {
		CatalogAdminsProductCollection products = productService.getAllProducts();
		return ResponseEntity.ok(products);
	}

	@GetMapping("/{productId}")
	public ResponseEntity<?> getProductById(@PathVariable String productId) throws ApiException {
		CatalogAdminsProduct product = productService.getProductById(productId);
		return ResponseEntity.ok(product);
	}

	@PostMapping
	public ResponseEntity<?> addProduct(@RequestBody CatalogAdminsProduct product) throws ApiException {
		CatalogAdminsProduct addedProduct = productService.addProduct(product);
		return ResponseEntity.ok(addedProduct);
	}

	@DeleteMapping("/{productId}")
	public ResponseEntity<?> deleteProduct(@PathVariable String productId) throws ApiException {
		productService.deleteProduct(productId);
		return ResponseEntity.ok().body("Product deleted Successfully");
	}
	
	@PutMapping("/{productCode}/variations")
    public ResponseEntity<?> enableProductVariations(
            @PathVariable String productCode,
            @RequestBody ProductVariationCollection productVariations) throws ApiException {
        
        ProductVariationCollection result = productService.enableProductVariations(productCode, productVariations);
        return ResponseEntity.ok(result);
    }
	
	// Get ALL variations ==> use this first to find variation keys
	@GetMapping("/{productCode}/variations")
	public ResponseEntity<?> getAllProductVariations(@PathVariable String productCode) throws ApiException {
	    ProductVariationPagedCollection result = productService.getAllProductVariations(productCode);
	    return ResponseEntity.ok(result);
	}

	// Get SINGLE variation by key needs to enable it 
	@GetMapping("/{productCode}/variations/{variationKey}")
	public ResponseEntity<?> getProductVariation(
	        @PathVariable String productCode,
	        @PathVariable String variationKey) throws ApiException {
	    ProductVariation result = productService.getProductVariation(productCode, variationKey);
	    return ResponseEntity.ok(result);
	}

}
