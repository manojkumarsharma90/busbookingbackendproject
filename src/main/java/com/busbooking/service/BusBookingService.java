package com.busbooking.service;

import java.time.LocalDate;
import java.util.List;

import com.busbooking.dto.BookingDto;
import com.busbooking.dto.SignUpRequestDto;
import com.busbooking.entity.BusBooking;
import com.busbooking.entity.RouteSchedule;

public interface BusBookingService {
	
	public List<RouteSchedule> getSchedules(String src,String dest,LocalDate dt);
	
	public RouteSchedule getSchedulebyId(Integer id);
	
	public BusBooking bookBus(BookingDto dto);
		
	
	  public String signup(SignUpRequestDto dto);
	  
	  public List<String> getBookedSeats(Integer scheduleId);
	  
	  public List<BusBooking> getBookingByCustomer(Integer custId);
	  
	  public Integer getCustomerId();
	  
	  public void validateTravelDate(LocalDate travelDate);
	  
	  
	  

}
