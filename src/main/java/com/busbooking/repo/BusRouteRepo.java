package com.busbooking.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.busbooking.entity.BusRoute;

@Repository
public interface BusRouteRepo extends JpaRepository<BusRoute, Integer> {

}
