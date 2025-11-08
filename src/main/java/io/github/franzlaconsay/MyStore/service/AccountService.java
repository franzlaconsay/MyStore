package io.github.franzlaconsay.MyStore.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import io.github.franzlaconsay.MyStore.dto.AccountResponse;
import io.github.franzlaconsay.MyStore.dto.CreateAccountRequest;
import io.github.franzlaconsay.MyStore.exception.ApiException;
import io.github.franzlaconsay.MyStore.mapper.AccountMapper;
import io.github.franzlaconsay.MyStore.model.Account;
import io.github.franzlaconsay.MyStore.model.Cart;
import io.github.franzlaconsay.MyStore.repository.*;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class AccountService {

	private final AccountRepository accountRepository;
	private final PasswordEncoder passwordEncoder;
	private final CartRepository cartRepository;
	private final AccountMapper accountMapper;
	
	public AccountResponse createAccount(CreateAccountRequest request) {
		if (accountRepository.findByUsername(request.getUsername()).isPresent()) {
			throw new ApiException("Username already exists", HttpStatus.BAD_REQUEST);
		}
		
		request.setPassword(passwordEncoder.encode(request.getPassword()));
		Account account = accountMapper.toEntity(request);
		account = accountRepository.save(account);
		
		Cart cart = new Cart();
		cart.setAccount(account);
		cartRepository.save(cart);
		
		return accountMapper.toDto(account);
	}
	
	public AccountResponse validateLogin(String username, String password) {
		Account account = accountRepository.findByUsername(username)
				.orElseThrow(() -> new ApiException("Invalid credentials", HttpStatus.BAD_REQUEST));
		if (!passwordEncoder.matches(password, account.getPassword())) {
			throw new ApiException("Invalid credentials", HttpStatus.BAD_REQUEST);
		}
		return accountMapper.toDto(account);
	}
}
