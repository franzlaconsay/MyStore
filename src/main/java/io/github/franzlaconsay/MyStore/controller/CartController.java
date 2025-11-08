package io.github.franzlaconsay.MyStore.controller;

import java.security.Principal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.franzlaconsay.MyStore.dto.CartResponse;
import io.github.franzlaconsay.MyStore.service.CartService;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/cart")
@AllArgsConstructor
public class CartController {
	private CartService cartService;

	@GetMapping
	public ResponseEntity<CartResponse> getCart(Principal principal) {
		return ResponseEntity.ok(cartService.getCart(principal.getName()));
	}
}
