package io.github.franzlaconsay.MyStore.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.franzlaconsay.MyStore.dto.AccountResponse;
import io.github.franzlaconsay.MyStore.dto.CreateAccountRequest;
import io.github.franzlaconsay.MyStore.service.AccountService;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/accounts")
@AllArgsConstructor
public class AccountController {

	private final AccountService accountService;
	
	@PostMapping
	public ResponseEntity<AccountResponse> createAccount(@RequestBody CreateAccountRequest request) {
		AccountResponse accountResponse = accountService.createAccount(request);
		return new ResponseEntity<AccountResponse>(accountResponse, HttpStatus.CREATED);
	}
}
