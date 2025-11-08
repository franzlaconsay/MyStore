package io.github.franzlaconsay.MyStore.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import io.github.franzlaconsay.MyStore.dto.CartResponse;
import io.github.franzlaconsay.MyStore.exception.ApiException;
import io.github.franzlaconsay.MyStore.mapper.CartMapper;
import io.github.franzlaconsay.MyStore.model.Account;
import io.github.franzlaconsay.MyStore.model.Cart;
import io.github.franzlaconsay.MyStore.repository.AccountRepository;
import io.github.franzlaconsay.MyStore.repository.CartRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CartService {
	private final AccountRepository accountRepository;
	private final CartRepository cartRepository;
	private final CartMapper cartMapper;
	
	public CartResponse getCart(String username) {
		Account account = accountRepository.findByUsername(username)
				.orElseThrow(() -> new ApiException("User not found", HttpStatus.BAD_REQUEST));
		
		Cart cart = cartRepository.findByAccount(account)
				.orElseThrow(() -> new ApiException("Cart not found", HttpStatus.BAD_REQUEST));
		
		return cartMapper.toDto(cart);
	}
}
