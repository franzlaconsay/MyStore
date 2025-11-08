package io.github.franzlaconsay.MyStore.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import io.github.franzlaconsay.MyStore.dto.CartResponse;
import io.github.franzlaconsay.MyStore.model.Cart;

@Mapper(componentModel = "spring", uses = { CartItemMapper.class })
public interface CartMapper {
	
	@Mapping(target = "items", source = "cartItems")
	@Mapping(target = "totalPrice", expression = "java(calculateTotal(cart))")
	CartResponse toDto(Cart cart);
	
	default Double calculateTotal(Cart cart) {
		return cart.getCartItems().stream()
				.mapToDouble(i -> i.getProduct().getPrice() * i.getQuantity())
				.sum();
	}
}
