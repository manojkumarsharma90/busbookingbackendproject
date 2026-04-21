package com.busbooking.exception;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.busbooking.dto.ErrorMessageDto;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(BadCredentialsException.class)
	@ResponseStatus(HttpStatus.UNAUTHORIZED)
	public ErrorMessageDto handleBadCredentials(BadCredentialsException ex) {
		ErrorMessageDto dto = new ErrorMessageDto();
		dto.setErrormsg(ex.getMessage());
		dto.setStatus(HttpStatus.UNAUTHORIZED.toString());
		dto.setTimeStamp(LocalDateTime.now());

		return dto;

	}

	@ExceptionHandler
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ErrorMessageDto handleValidation(CgValidationException ex) {
		Map<String, List<String>> errMap = new HashMap<>();

		List<FieldError> err = ex.getErrors();

		for (FieldError fr : err) {
			errMap.computeIfAbsent(fr.getField(), key -> new ArrayList()).add(fr.getDefaultMessage());

		}

		ErrorMessageDto dto = new ErrorMessageDto();
		dto.setErrormsg("validation failed");
		dto.setErrMap(errMap);
		dto.setTimeStamp(LocalDateTime.now());
		dto.setStatus(HttpStatus.NOT_FOUND.toString());
		return dto;

	}
	
	

   
    @ExceptionHandler(UserNameAlreadyExistException.class)
    public ResponseEntity<ErrorMessageDto> handleUserExist(UserNameAlreadyExistException ex) {
        return buildError(ex.getMessage(), HttpStatus.CONFLICT);
    }

  
    @ExceptionHandler(CustomerNotFoundException.class)
    public ResponseEntity<ErrorMessageDto> handleCustomer(CustomerNotFoundException ex) {
        return buildError(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

   
    @ExceptionHandler(ScheduleNotFoundException.class)
    public ResponseEntity<ErrorMessageDto> handleSchedule(ScheduleNotFoundException ex) {
        return buildError(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    
    @ExceptionHandler(SeatNotAvailableException.class)
    public ResponseEntity<ErrorMessageDto> handleSeat(SeatNotAvailableException ex) {
        return buildError(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(InvalidBookingException.class)
    public ResponseEntity<ErrorMessageDto> handleInvalidBooking(InvalidBookingException ex) {
        return buildError(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

   
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorMessageDto> handleIllegalArg(IllegalArgumentException ex) {
        return buildError(ex.getMessage(), HttpStatus.BAD_REQUEST);
    }

   

    
    private ResponseEntity<ErrorMessageDto> buildError(String message, HttpStatus status) {

        ErrorMessageDto err = new ErrorMessageDto();
        err.setErrormsg(message);
        err.setStatus(status.toString());
        err.setTimeStamp(LocalDateTime.now());

        return new ResponseEntity<>(err, status);
    }
	
	
	
	
	
	

}
