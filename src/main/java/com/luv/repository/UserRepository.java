package com.luv.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.luv.entity.User;


public interface UserRepository extends JpaRepository<User, Integer>{
	
	  Page<User> findByNameContainingIgnoreCase(String name, Pageable pageable);

}
