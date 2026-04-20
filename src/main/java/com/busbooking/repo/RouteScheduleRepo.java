package com.busbooking.repo;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.busbooking.entity.RouteSchedule;

@Repository
public interface RouteScheduleRepo extends JpaRepository<RouteSchedule, Integer> {
	
	@Query("SELECT s FROM RouteSchedule s WHERE LOWER(s.busRoute.src)=LOWER(:src) AND LOWER(s.busRoute.dest)=LOWER(:dest) AND s.scheduleDt=:date")
	public List<RouteSchedule> getSchedules(
			@Param("src") String src,
			@Param("dest") String dest,
			@Param("date") LocalDate date
			);
	
	

}
