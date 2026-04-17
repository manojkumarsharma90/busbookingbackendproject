package com.busbooking.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.busbooking.entity.BusBooking;

@Repository
public interface BusBookingRepo extends JpaRepository<BusBooking, Integer> {
	
	  List<BusBooking> findByCustomerCustId(Integer custId);

}
