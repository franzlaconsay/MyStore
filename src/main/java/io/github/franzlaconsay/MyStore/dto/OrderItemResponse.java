package io.github.franzlaconsay.MyStore.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class OrderItemResponse {
	private Long productId;
	private String productName;
	private Double price;
	private Integer quantity;
}
