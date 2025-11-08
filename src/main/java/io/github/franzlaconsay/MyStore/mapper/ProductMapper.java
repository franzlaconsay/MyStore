package io.github.franzlaconsay.MyStore.mapper;

import org.mapstruct.Mapper;

import io.github.franzlaconsay.MyStore.dto.ProductResponse;
import io.github.franzlaconsay.MyStore.model.Product;

@Mapper(componentModel = "spring")
public interface ProductMapper {
	
	ProductResponse toDto(Product product); 
}
