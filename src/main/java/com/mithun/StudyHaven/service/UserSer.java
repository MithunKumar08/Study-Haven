package com.mithun.StudyHaven.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.mithun.StudyHaven.dto.UserDto;

public interface UserSer {
	
	ResponseEntity<String> saveUser(UserDto userDTO);

    ResponseEntity<List<UserDto>> getAllUsers();

    ResponseEntity<UserDto> getUserById(Integer id);

    ResponseEntity<UserDto> updateUser(Integer id, UserDto userDTO);

    ResponseEntity<String> deleteUser(Integer id);

}
