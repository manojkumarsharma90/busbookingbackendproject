package com.busbooking.entity;

import java.time.LocalDate;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name="bus_booking")
public class BusBooking {
	
	
	
	public BusBooking() {
		
	}

	public BusBooking(Integer bid, LocalDate bookingDt, String bookingStatus, Customer customer) {
		super();
		this.bid = bid;
		this.bookingDt = bookingDt;
		this.bookingStatus = bookingStatus;
		this.customer = customer;
	}
	
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	@Column(name="b_id")
	private Integer bid;
	
	@Column(name="booking_dt")
	private LocalDate bookingDt;
	
	@Column(name="booking_status")
	private String bookingStatus;
	
	@ManyToOne()
	@JoinColumn(name="cust_id")
	private Customer customer;
	
	  @ManyToOne
	    @JoinColumn(name = "rs_id") // FK
	    private RouteSchedule schedule;
	  
	  @OneToMany(mappedBy = "busBooking")
	  private Set<Passenger> psgSet;

	  public Set<Passenger> getPsgSet() {
		return psgSet;
	}

	  public void setPsgSet(Set<Passenger> psgSet) {
		  this.psgSet = psgSet;
	  }

	  public Integer getBid() {
		  return bid;
	  }

	  public void setBid(Integer bid) {
		  this.bid = bid;
	  }

	  public LocalDate getBookingDt() {
		  return bookingDt;
	  }

	  public void setBookingDt(LocalDate bookingDt) {
		  this.bookingDt = bookingDt;
	  }

	  public String getBookingStatus() {
		  return bookingStatus;
	  }

	  public void setBookingStatus(String bookingStatus) {
		  this.bookingStatus = bookingStatus;
	  }

	  public Customer getCustomer() {
		  return customer;
	  }

	  public void setCustomer(Customer customer) {
		  this.customer = customer;
	  }

	  public RouteSchedule getSchedule() {
		  return schedule;
	  }

	  public void setSchedule(RouteSchedule schedule) {
		  this.schedule = schedule;
	  }



	
	
	
	

}
