package com.busbooking.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.busbooking.dto.SignUpRequestDto;
import com.busbooking.exception.CgValidationException;
import com.busbooking.service.BusBookingService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class SignUpContoller {
	

    @Autowired
    private BusBookingService service;

    @PostMapping("/signup")
    public ResponseEntity<Map<String, String>> signup(@Valid @RequestBody SignUpRequestDto dto,BindingResult br) {
    	
    	if(br.hasErrors()) {
    		throw new CgValidationException(br.getFieldErrors());
    	}

        service.signup(dto);

        Map<String, String> response = new HashMap<>();
        response.put("message", "User registered successfully");

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}