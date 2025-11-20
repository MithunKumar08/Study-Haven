package com.mithun.StudyHaven.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mithun.StudyHaven.model.User;



@Repository
public interface UserRepo extends JpaRepository<User, Integer> {
	
	User findByUserName(String userName);
	
	 boolean existsByUserNameAndUserEmail(String userName, String userEmail);
}