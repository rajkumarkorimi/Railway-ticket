package com.railway.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.railway.entity.User;

@Repository
public interface UserRepo extends JpaRepository<User, String>{
	
	List<User> findByEmail(String email);
	
	List<User> findByEmailAndPassword(String email, String password);
}

