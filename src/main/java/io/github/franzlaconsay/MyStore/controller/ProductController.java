package io.github.franzlaconsay.MyStore.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.franzlaconsay.MyStore.dto.ProductResponse;
import io.github.franzlaconsay.MyStore.service.ProductService;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/products")
@AllArgsConstructor
public class ProductController {
	private final ProductService productService;
	
	@GetMapping
	public List<ProductResponse> getProducts() {
		return productService.getProducts();
	}
}
