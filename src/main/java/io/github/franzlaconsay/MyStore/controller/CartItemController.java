package io.github.franzlaconsay.MyStore.controller;

import java.security.Principal;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.franzlaconsay.MyStore.dto.AddCartItemRequest;
import io.github.franzlaconsay.MyStore.dto.CartResponse;
import io.github.franzlaconsay.MyStore.service.CartItemService;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/cart/items")
@AllArgsConstructor
public class CartItemController {
	
	private final CartItemService cartItemService;
	
	@PostMapping
	public ResponseEntity<CartResponse> addItem(@RequestBody AddCartItemRequest request, Principal principal) {
		return ResponseEntity.ok(cartItemService.addItem(request, principal.getName()));
	}
	
	@DeleteMapping("/{productId}")
	public ResponseEntity<CartResponse> removeItem(@PathVariable Long productId, Principal principal) {
		return ResponseEntity.ok(cartItemService.removeItem(productId, principal.getName()));
	}
}
