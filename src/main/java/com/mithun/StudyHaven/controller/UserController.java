package com.mithun.StudyHaven.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.mithun.StudyHaven.dto.UserDto;
import com.mithun.StudyHaven.model.User;
import com.mithun.StudyHaven.service.JwtService;

import jakarta.validation.Valid;

import com.mithun.StudyHaven.ServiceImpl.UserService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/user")
public class UserController {
    
	 @Autowired
	 private UserService userService;
	 
	 @Autowired
	 private AuthenticationManager authenticationManager;
	 

	    @GetMapping("getall")
	    @PreAuthorize("hasAuthority('USER')")
	    public ResponseEntity<List<UserDto>> getAllUsers() {
	        return userService.getAllUsers();
	    }

	    @GetMapping("get/{id}")
	    public  ResponseEntity<UserDto> getUserById(@PathVariable int id) {
	        return userService.getUserById(id);
	    }

	    
	    @PostMapping("/register")
	    public ResponseEntity<Map<String, Object>> registerUser(@RequestBody UserDto userDTO) {
	        return userService.saveUser(userDTO);
	    }
	    
	    
	    @PostMapping("/login")
	    public ResponseEntity<?> login(@Valid @RequestBody UserDto userDTO) {
	        try {
	            Authentication authentication = authenticationManager
	                    .authenticate(new UsernamePasswordAuthenticationToken(userDTO.getUserName(), userDTO.getUserPassword()));

	            if (authentication.isAuthenticated()) {
	                UserDetails userDetails = (UserDetails) authentication.getPrincipal();
	                String userRole = userDetails.getAuthorities().stream()
	                        .map(GrantedAuthority::getAuthority)
	                        .findFirst()
	                        .orElse("");

	                System.out.println("User authenticated: " + userDTO.getUserName());
	                String token = JwtService.generateToken(userDetails);

	                Map<String, String> response = new HashMap<>();
	                response.put("token", token);
	                response.put("role", userRole);

	                return ResponseEntity.ok(response);
	            } else {
	                System.out.println("Authentication failed for user: " + userDTO.getUserName());
	                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Login Failed");
	            }
	        } catch (Exception e) {
	            System.out.println("Login failed for user: " + userDTO.getUserName() + " with error: " + e.getMessage());
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Login Failed: " + e.getMessage());
	        }
	    }
	    
	    
	    @PutMapping("update/{id}")
	    public  ResponseEntity<UserDto> updateUser(@PathVariable int id,@Valid @RequestBody UserDto userDTO) {
	        return userService.updateUser(id, userDTO);
	    }

	    @DeleteMapping("delete/{id}")
	    public  ResponseEntity<String> deleteUser(@PathVariable int id) {
	        return userService.deleteUser(id);
	    }
}