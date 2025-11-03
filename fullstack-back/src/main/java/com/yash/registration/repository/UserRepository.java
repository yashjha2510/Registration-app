package com.yash.registration.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.yash.registration.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
}
