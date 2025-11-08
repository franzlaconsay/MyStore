package io.github.franzlaconsay.MyStore.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import io.github.franzlaconsay.MyStore.dto.OrderItemResponse;
import io.github.franzlaconsay.MyStore.model.OrderItem;

@Mapper(componentModel = "spring")
public interface OrderItemMapper {

	@Mapping(target = "productId", source = "product.id")
    @Mapping(target = "productName", source = "product.name")
    @Mapping(target = "price", source = "product.price")
	OrderItemResponse toDto(OrderItem orderItem);
}
