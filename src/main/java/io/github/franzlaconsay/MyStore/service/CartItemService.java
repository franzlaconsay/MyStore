package io.github.franzlaconsay.MyStore.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import io.github.franzlaconsay.MyStore.dto.AddCartItemRequest;
import io.github.franzlaconsay.MyStore.dto.CartResponse;
import io.github.franzlaconsay.MyStore.exception.ApiException;
import io.github.franzlaconsay.MyStore.mapper.CartMapper;
import io.github.franzlaconsay.MyStore.model.Account;
import io.github.franzlaconsay.MyStore.model.Cart;
import io.github.franzlaconsay.MyStore.model.CartItem;
import io.github.franzlaconsay.MyStore.model.Product;
import io.github.franzlaconsay.MyStore.repository.AccountRepository;
import io.github.franzlaconsay.MyStore.repository.CartItemRepository;
import io.github.franzlaconsay.MyStore.repository.CartRepository;
import io.github.franzlaconsay.MyStore.repository.ProductRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class CartItemService {

	private final AccountRepository accountRepository;
	private final ProductRepository productRepository;
	private final CartRepository cartRepository;
	private final CartItemRepository cartItemRepository;
	private final CartMapper cartMapper;
	
	public CartResponse addItem(AddCartItemRequest request, String username) {
		Account account = accountRepository.findByUsername(username)
				.orElseThrow(() -> new ApiException("User not found", HttpStatus.BAD_REQUEST));
		
		Product product = productRepository.findById(request.getProductId())
				.orElseThrow(() -> new ApiException("Product not found", HttpStatus.BAD_REQUEST));
		
		Cart cart = cartRepository.findByAccount(account)
				.orElseThrow(() -> new ApiException("Cart not found", HttpStatus.INTERNAL_SERVER_ERROR));
		
		CartItem cartItem = cartItemRepository.findByCartAndProduct(cart, product).orElse(null);
		
		if (cartItem == null) {
			cartItem = new CartItem();
			cartItem.setCart(cart);
			cartItem.setProduct(product);
			cartItem.setQuantity(request.getQuantity());
		} else {
			cartItem.setQuantity(cartItem.getQuantity() + request.getQuantity());
		}
		
		cart.getCartItems().add(cartItem);
		cartRepository.save(cart);
		
		return cartMapper.toDto(cart);
	}
	
	public CartResponse removeItem(Long productId, String username) {
		Account account = accountRepository.findByUsername(username)
				.orElseThrow(() -> new ApiException("User not found", HttpStatus.BAD_REQUEST));
		
		Cart cart = cartRepository.findByAccount(account)
				.orElseThrow(() -> new ApiException("Cart not found", HttpStatus.INTERNAL_SERVER_ERROR));
		
		CartItem cartItem = cart.getCartItems().stream()
				.filter((item) -> item.getProduct().getId().equals(productId))
				.findFirst()
				.orElseThrow(() -> new ApiException("Item not found", HttpStatus.BAD_REQUEST));
		
		cart.getCartItems().remove(cartItem);
		cartRepository.save(cart);
		
		return cartMapper.toDto(cart);
	}
}
