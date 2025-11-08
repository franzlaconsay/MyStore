package io.github.franzlaconsay.MyStore.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class OrderResponse {
	private Long id;
	private List<OrderItemResponse> items;
	private Double totalPrice;
	private LocalDateTime orderDate;
	private String status;
}
