package com.busbooking.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.busbooking.dto.BookingDto;
import com.busbooking.entity.BusBooking;
import com.busbooking.entity.RouteSchedule;
import com.busbooking.service.BusBookingService;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/bus")
public class BusBookingController {

    @Autowired
    private BusBookingService service;

    @GetMapping("/schedules")
    public List<RouteSchedule> getSchedules(
            @RequestParam String src,
            @RequestParam String dest,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        return service.getSchedules(src, dest, date);
    }
    
    
    @PostMapping("/addbusbooking")
    public ResponseEntity<BusBooking> bookBus(@RequestBody BookingDto dto){
    	
 
    	BusBooking book=service.bookBus(dto);
    	
    	return new ResponseEntity<>(book,HttpStatus.CREATED);
    	
    }

}
