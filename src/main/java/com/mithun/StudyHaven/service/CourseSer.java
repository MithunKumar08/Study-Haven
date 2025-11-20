package com.mithun.StudyHaven.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.mithun.StudyHaven.dto.CourseDto;

public interface CourseSer {
	
	ResponseEntity<List<CourseDto>> getAllCourses();

    ResponseEntity<CourseDto> getCourseById(Integer id);

    ResponseEntity<CourseDto> saveCourse(CourseDto courseDTO);

    ResponseEntity<CourseDto> updateCourse(Integer id, CourseDto courseDTO);

    ResponseEntity<String> deleteCourse(Integer id);

}
