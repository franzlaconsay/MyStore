package io.github.franzlaconsay.MyStore.service;

import java.util.List;

import org.springframework.stereotype.Service;

import io.github.franzlaconsay.MyStore.dto.ProductResponse;
import io.github.franzlaconsay.MyStore.mapper.ProductMapper;
import io.github.franzlaconsay.MyStore.repository.ProductRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProductService {
	private final ProductRepository productRepository;
	private final ProductMapper productMapper;
	
	public List<ProductResponse> getProducts() {
		return productRepository.findAll().stream().map(productMapper::toDto).toList();
	}
}
