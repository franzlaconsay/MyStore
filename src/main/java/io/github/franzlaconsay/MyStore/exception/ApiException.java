package io.github.franzlaconsay.MyStore.exception;

import org.springframework.http.HttpStatus;

import lombok.Getter;

@Getter
public class ApiException extends RuntimeException {
	private static final long serialVersionUID = 1L;
	
	private final HttpStatus status;
	
	public ApiException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
}
