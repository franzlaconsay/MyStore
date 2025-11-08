package io.github.franzlaconsay.MyStore.controller;

import java.security.Principal;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.franzlaconsay.MyStore.dto.OrderResponse;
import io.github.franzlaconsay.MyStore.service.OrderService;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@AllArgsConstructor
public class OrderController {
	private final OrderService orderService;
	
	@PostMapping
	public ResponseEntity<OrderResponse> placeOrder(Principal principal) {
		return ResponseEntity.ok(orderService.placeOrder(principal.getName()));
	}
	
	@GetMapping
	public ResponseEntity<List<OrderResponse>> getOrders(Principal principal) {
		return ResponseEntity.ok(orderService.getOrders(principal.getName()));
	}
}
