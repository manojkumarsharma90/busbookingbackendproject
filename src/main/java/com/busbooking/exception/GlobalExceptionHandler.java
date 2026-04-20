package com.busbooking.exception;

import java.time.LocalDateTime;
import java.time.LocalTime;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.busbooking.dto.ErrorMessageDto;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(BadCredentialsException.class)
	@ResponseStatus(HttpStatus.UNAUTHORIZED)
	public ErrorMessageDto handleBadCredentials(BadCredentialsException ex) {
	    ErrorMessageDto dto=new ErrorMessageDto();
	    dto.setErrormsg(ex.getMessage());
	    dto.setStatus(HttpStatus.UNAUTHORIZED.toString());
	    dto.setTimeStamp(LocalDateTime.now());
	    
	    return dto;
		
	}

}
