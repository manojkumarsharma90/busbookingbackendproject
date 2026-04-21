package com.busbooking.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.busbooking.entity.Customer;

@Repository
public interface CustomerRepo extends JpaRepository<Customer, Integer> {
	
	Optional<Customer> findByUsername(String username);
	
	@Query("select c.custId from Customer c where c.username=:username")
	public Integer getCustomerId( @Param("username") String username);

}
