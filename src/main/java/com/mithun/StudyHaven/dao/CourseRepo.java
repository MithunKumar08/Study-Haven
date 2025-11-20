package com.mithun.StudyHaven.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mithun.StudyHaven.model.Course;


@Repository
public interface CourseRepo extends JpaRepository<Course, Integer>{

}
