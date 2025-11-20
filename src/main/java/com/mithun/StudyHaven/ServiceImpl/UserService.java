package com.mithun.StudyHaven.ServiceImpl;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.mithun.StudyHaven.dao.CourseRepo;
import com.mithun.StudyHaven.dao.UserRepo;
import com.mithun.StudyHaven.dto.CourseDto;
import com.mithun.StudyHaven.dto.UserDto;
import com.mithun.StudyHaven.exception.CourseNotFoundException;
import com.mithun.StudyHaven.exception.UserNotFoundException;
import com.mithun.StudyHaven.model.Course;
import com.mithun.StudyHaven.model.User;
import com.mithun.StudyHaven.service.UserSer;

@Service
public class UserService implements UserSer{
    
	@Autowired
    private UserRepo userRepository;
	
	@Autowired
	private CourseRepo courseRepository;

    @Autowired
    private ModelMapper modelMapper;
    
    @Autowired
    private BCryptPasswordEncoder encoder;

    public ResponseEntity saveUser(UserDto userDTO) {
        Map<String, Object> response = new HashMap<>();

        if (userRepository.existsByUserNameAndUserEmail(userDTO.getUserName(), userDTO.getUserEmail())) {
            response.put("message", "User already exists");
            response.put("status", HttpStatus.CONFLICT.value());
            return new ResponseEntity<>(response, HttpStatus.CONFLICT);
        }

        User user = modelMapper.map(userDTO, User.class);
        user.setUserPassword(encoder.encode(user.getUserPassword()));

        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("ROLE_USER");
        }

        User savedUser = userRepository.save(user);
        response.put("message", "User Registered Successfully and can LOGIN");
        response.put("status", HttpStatus.CREATED.value());
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    // Get all users
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<User> users = userRepository.findAll();
        List<UserDto> userDtos = users.stream()
                .map(user -> modelMapper.map(user, UserDto.class))
                .collect(Collectors.toList());
        return new ResponseEntity<>(userDtos, HttpStatus.OK);
    }

    // Get user by ID
    public ResponseEntity<UserDto> getUserById(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        UserDto userDto = modelMapper.map(user, UserDto.class);
        return new ResponseEntity<>(userDto, HttpStatus.OK);
    }

    // Update user
    public ResponseEntity<UserDto> updateUser(Integer id, UserDto userDTO) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));

        user.setUserName(userDTO.getUserName());
        user.setUserEmail(userDTO.getUserEmail());
        user.setUserPassword(encoder.encode(userDTO.getUserPassword()));

        // Update courses if provided
        if (userDTO.getCourses() != null) {
            List<Course> courses = userDTO.getCourses().stream()
                .map(courseDto -> {
                    Course course = courseRepository.findById(courseDto.getCourseId())
                        .orElseThrow(() -> new CourseNotFoundException("Course not found"));
                    course.getUsers().add(user); // Add the user to the course
                    return course;
                })
                .collect(Collectors.toList());
            user.setCourses(courses);
        }

        User updatedUser = userRepository.save(user);
        UserDto updatedUserDto = modelMapper.map(updatedUser, UserDto.class);
        return new ResponseEntity<>(updatedUserDto, HttpStatus.OK);
    }

    // Delete user
    public ResponseEntity<String> deleteUser(Integer id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found"));
        userRepository.delete(user);
        return new ResponseEntity<>("User Deleted",HttpStatus.NO_CONTENT);
    }
}