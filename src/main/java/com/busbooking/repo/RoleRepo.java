package com.busbooking.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.busbooking.entity.Role;
import com.busbooking.entity.RolePk;

@Repository
public interface RoleRepo extends JpaRepository<Role, RolePk>{

}




