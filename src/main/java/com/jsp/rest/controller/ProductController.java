package com.jsp.rest.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.rest.service.ProductService;
import com.kibocommerce.sdk.catalogadministration.models.CatalogAdminsProduct;
import com.kibocommerce.sdk.catalogadministration.models.CatalogAdminsProductCollection;
import com.kibocommerce.sdk.common.ApiException;

@RestController
@RequestMapping("/products")
public class ProductController {
   
	@Autowired
	private ProductService productService;
	
	@GetMapping
	public ResponseEntity<?> getAllProducts(){
		try {
			CatalogAdminsProductCollection products = productService.getAllProducts();
			return ResponseEntity.ok(products);
		}catch(ApiException e) {
			return ResponseEntity.status(e.getCode()).body(e.getMessage());

		}
	}
	
	@GetMapping("/{productId}")
	public ResponseEntity<?> getProductById(@PathVariable String productId)
	{
		try {
			CatalogAdminsProduct product =  productService.getProductById(productId);
			return ResponseEntity.ok(product);
		}
		catch(ApiException e) {
			return ResponseEntity.status(e.getCode()).body(e.getMessage());
		}
			
	}
	
	@PostMapping
	public ResponseEntity<?> addProduct(@RequestBody CatalogAdminsProduct product){
		try {		
			CatalogAdminsProduct addedProduct =  productService.addProduct(product);
			return ResponseEntity.ok(addedProduct);
		}catch(ApiException e) {
			return ResponseEntity.status(e.getCode()).body(e.getMessage());
		}
	}
	
	@DeleteMapping("/{productId}")
	public ResponseEntity<?> deleteProduct(@PathVariable String productId){
		try {
			productService.deleteProduct(productId);
			return ResponseEntity.ok().body("Product deleted");
		}catch(ApiException e) {
			return ResponseEntity.status(e.getCode()).body(e.getMessage());
		}
	}
	
	
}
