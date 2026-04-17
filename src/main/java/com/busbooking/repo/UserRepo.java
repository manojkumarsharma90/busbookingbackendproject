package com.busbooking.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.busbooking.entity.User;

@Repository
public interface UserRepo extends JpaRepository<User, String>{
	
    boolean existsById(String username);
	
}
