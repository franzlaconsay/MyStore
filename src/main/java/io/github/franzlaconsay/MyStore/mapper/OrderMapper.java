package io.github.franzlaconsay.MyStore.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import io.github.franzlaconsay.MyStore.dto.OrderResponse;
import io.github.franzlaconsay.MyStore.model.Orders;

@Mapper(componentModel = "spring", uses = { OrderItemMapper.class })
public interface OrderMapper {

	@Mapping(target = "items", source = "orderItems")
	@Mapping(target = "totalPrice", expression = "java(calculateTotal(order))")
	OrderResponse toDto(Orders order);
	
	default Double calculateTotal(Orders order) {
		return order.getOrderItems().stream()
				.mapToDouble(i -> i.getProduct().getPrice() * i.getQuantity())
				.sum();
	}
}
