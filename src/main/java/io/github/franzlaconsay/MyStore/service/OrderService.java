package io.github.franzlaconsay.MyStore.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import io.github.franzlaconsay.MyStore.dto.OrderResponse;
import io.github.franzlaconsay.MyStore.exception.ApiException;
import io.github.franzlaconsay.MyStore.mapper.OrderMapper;
import io.github.franzlaconsay.MyStore.model.Account;
import io.github.franzlaconsay.MyStore.model.Cart;
import io.github.franzlaconsay.MyStore.model.OrderItem;
import io.github.franzlaconsay.MyStore.model.Orders;
import io.github.franzlaconsay.MyStore.repository.AccountRepository;
import io.github.franzlaconsay.MyStore.repository.CartRepository;
import io.github.franzlaconsay.MyStore.repository.OrderRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class OrderService {
	private final AccountRepository accountRepository;
	private final CartRepository cartRepository;
	private final OrderRepository orderRepository;
	private final OrderMapper orderMapper;

	public OrderResponse placeOrder(String username) {
		Account account = accountRepository.findByUsername(username)
				.orElseThrow(() -> new ApiException("User not found", HttpStatus.BAD_REQUEST));
		
		Cart cart = cartRepository.findByAccount(account)
				.orElseThrow(() -> new ApiException("Cart not found", HttpStatus.BAD_REQUEST));
		
		if (cart.getCartItems().isEmpty()) {
			throw new ApiException("Cart is empty", HttpStatus.BAD_REQUEST);
		}
		
		Orders order = new Orders();
		order.setAccount(account);
		order.setOrderItems(cart.getCartItems().stream()
				.map(item -> new OrderItem(null, order, item.getProduct(), item.getQuantity()))
				.toList());
		order.setOrderDate(LocalDateTime.now());
		order.setStatus("Pending");
		
		orderRepository.save(order);
		
		cart.getCartItems().clear();
		cartRepository.save(cart);
		
		return orderMapper.toDto(order);
	}
	
	public List<OrderResponse> getOrders(String username) {
		Account account = accountRepository.findByUsername(username)
				.orElseThrow(() -> new ApiException("User not found", HttpStatus.BAD_REQUEST));
		
		return orderRepository.findByAccount(account).stream().map(order -> orderMapper.toDto(order)).toList();
	}
}
