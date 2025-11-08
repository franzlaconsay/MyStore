package io.github.franzlaconsay.MyStore.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import io.github.franzlaconsay.MyStore.dto.CartItemResponse;
import io.github.franzlaconsay.MyStore.model.CartItem;

@Mapper(componentModel = "spring")
public interface CartItemMapper {
	
	@Mapping(target = "productId", source = "product.id")
    @Mapping(target = "productName", source = "product.name")
    @Mapping(target = "price", source = "product.price")
	CartItemResponse toDto(CartItem cartItem);
}
