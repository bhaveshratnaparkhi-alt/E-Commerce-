package com.study.ecommerce.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.study.ecommerce.entities.User;

public interface UserRepository extends JpaRepository<User, String> {
 
	
	// custom query Method  existsByFieldName  findByFeildName
	boolean existsByEmail(String email);
	Optional<User> findByEmail(String email);
}
