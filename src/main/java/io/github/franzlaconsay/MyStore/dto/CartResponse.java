package io.github.franzlaconsay.MyStore.dto;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CartResponse {
	private Long id;
	private List<CartItemResponse> items;
	private Double totalPrice;
}
