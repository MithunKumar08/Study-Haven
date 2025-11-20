package com.mithun.StudyHaven.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import com.mithun.StudyHaven.dto.AssenmentDto;
import com.mithun.StudyHaven.ServiceImpl.AssignmentService;

@RestController
@RequestMapping("assignment")
public class AssesmentController {
	
	@Autowired
    private AssignmentService assignmentService;

    @GetMapping("getall")
    public ResponseEntity<List<AssenmentDto>> getAllAssignments() {
        return assignmentService.getAllAssignments();
    }

    @GetMapping("get/{id}")
    public ResponseEntity<AssenmentDto> getAssignmentById(@PathVariable int id) {
        return assignmentService.getAssignmentById(id);
    }

    @PostMapping("add")
    public ResponseEntity<AssenmentDto> createAssignment(@RequestBody AssenmentDto assignmentDTO) {
        return assignmentService.saveAssignment(assignmentDTO);
    }

    @PutMapping("update/{id}")
    public ResponseEntity<AssenmentDto> updateAssignment(@PathVariable int id, @RequestBody AssenmentDto assignmentDTO) {
        return assignmentService.updateAssignment(id, assignmentDTO);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteAssignment(@PathVariable int id) {
        return assignmentService.deleteAssignment(id);
    }

}
