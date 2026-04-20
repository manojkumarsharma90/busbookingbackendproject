package com.busbooking.dto;

import java.time.LocalDate;
import java.util.List;

public class BookingDto {
	
	private LocalDate bookingDt;
	
	private Integer schId;
	
//	private Integer custId;
	
	private List<PassengerDto> passenger;
	
	
	public BookingDto() {
		super();
	}

	
	public BookingDto(LocalDate bookingDt, Integer schId,  Integer noOfSeats,
			List<PassengerDto> passenger) {
		super();
		this.bookingDt = bookingDt;
		this.schId = schId;
//		this.custId = custId;
		
		this.passenger = passenger;
	}


	

	public LocalDate getBookingDt() {
		return bookingDt;
	}

	public void setBookingDt(LocalDate bookingDt) {
		this.bookingDt = bookingDt;
	}

	public Integer getSchId() {
		return schId;
	}

	public void setSchId(Integer schId) {
		this.schId = schId;
	}

//	public Integer getCustId() {
//		return custId;
//	}
//
//	public void setCustId(Integer custId) {
//		this.custId = custId;
//	}



	public List<PassengerDto> getPassenger() {
		return passenger;
	}

	public void setPassenger(List<PassengerDto> passenger) {
		this.passenger = passenger;
	}
	
	
	
	

}
