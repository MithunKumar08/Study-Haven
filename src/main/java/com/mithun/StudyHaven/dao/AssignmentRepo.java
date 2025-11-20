package com.mithun.StudyHaven.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mithun.StudyHaven.model.Assignment;

public interface AssignmentRepo extends JpaRepository<Assignment, Integer>{

}
