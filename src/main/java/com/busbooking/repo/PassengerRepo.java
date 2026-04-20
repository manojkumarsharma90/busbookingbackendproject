package com.busbooking.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.busbooking.entity.Passenger;

@Repository
public interface PassengerRepo extends JpaRepository<Passenger, Integer> {
	

	@Query("SELECT p.seatNo FROM Passenger p " +
		       "JOIN p.busBooking b " +
		       "WHERE b.schedule.rsId = :scheduleId")
		List<String> findBookedSeatsByScheduleId(@Param("scheduleId") Integer scheduleId);
}
