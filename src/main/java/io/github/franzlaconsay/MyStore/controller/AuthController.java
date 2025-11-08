package io.github.franzlaconsay.MyStore.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.franzlaconsay.MyStore.dto.AccountResponse;
import io.github.franzlaconsay.MyStore.dto.LoginRequest;
import io.github.franzlaconsay.MyStore.dto.LoginResponse;
import io.github.franzlaconsay.MyStore.service.AccountService;
import io.github.franzlaconsay.MyStore.service.JwtService;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/auth")
@AllArgsConstructor
public class AuthController {
	
	private final AccountService accountService;
	private final JwtService jwtService;
	
	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
		AccountResponse account = accountService.validateLogin(request.getUsername(), request.getPassword());
		String token = jwtService.generateToken(account.getUsername());
		return ResponseEntity.ok(new LoginResponse(token));
	}
}
