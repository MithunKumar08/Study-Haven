package com.mithun.StudyHaven.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import com.mithun.StudyHaven.dto.CourseDto;

import jakarta.validation.Valid;

import com.mithun.StudyHaven.ServiceImpl.CourseService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("course")
public class CourseController {
	
	@Autowired
    private CourseService courseService;

	
    @GetMapping("getall")
    @PreAuthorize("hasAuthority('USER')")
    public ResponseEntity<List<CourseDto>> getAllCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("get/{id}")
    @PreAuthorize("hasAuthority('USER')")
    public ResponseEntity<CourseDto> getCourseById(@PathVariable int id) {
        return courseService.getCourseById(id);
    }

    @PostMapping("add")
    public ResponseEntity<CourseDto> createCourse(@Valid @RequestBody CourseDto courseDTO) {
        return courseService.saveCourse(courseDTO);
    }

    @PutMapping("update/{id}")
    public ResponseEntity<CourseDto> updateCourse(@PathVariable int id, @Valid @RequestBody CourseDto courseDTO) {
        return courseService.updateCourse(id, courseDTO);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteCourse(@PathVariable int id) {
        return courseService.deleteCourse(id);
    }

}
