package com.mithun.StudyHaven.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.mithun.StudyHaven.dto.AssenmentDto;

public interface AssignmentSer {
	
	ResponseEntity<List<AssenmentDto>> getAllAssignments();

    ResponseEntity<AssenmentDto> getAssignmentById(Integer id);

    ResponseEntity<AssenmentDto> saveAssignment(AssenmentDto assignmentDTO);

    ResponseEntity<AssenmentDto> updateAssignment(Integer id, AssenmentDto assignmentDTO);

    ResponseEntity<String> deleteAssignment(Integer id);

}
