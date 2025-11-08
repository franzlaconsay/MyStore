package io.github.franzlaconsay.MyStore.mapper;

import org.mapstruct.Mapper;

import io.github.franzlaconsay.MyStore.dto.AccountResponse;
import io.github.franzlaconsay.MyStore.dto.CreateAccountRequest;
import io.github.franzlaconsay.MyStore.model.Account;

@Mapper(componentModel = "spring")
public interface AccountMapper {

	Account toEntity(CreateAccountRequest request);
	
	AccountResponse toDto(Account account);
}
