package com.mithun.StudyHaven.ServiceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mithun.StudyHaven.dao.AssignmentRepo;
import com.mithun.StudyHaven.dao.CourseRepo;
import com.mithun.StudyHaven.dto.AssenmentDto;
import com.mithun.StudyHaven.exception.CourseNotFoundException;
import com.mithun.StudyHaven.model.Assignment;
import com.mithun.StudyHaven.model.Course;
import com.mithun.StudyHaven.service.AssignmentSer;

@Service
public class AssignmentService implements AssignmentSer{
	@Autowired
    private AssignmentRepo assignmentRepository;
	
	@Autowired
	private CourseRepo courseRepository;

    @Autowired
    private ModelMapper modelMapper;

    public ResponseEntity<List<AssenmentDto>> getAllAssignments() {
        List<Assignment> assignments = assignmentRepository.findAll();
        List<AssenmentDto> assignmentDto = assignments.stream()
                          .map(assignment -> modelMapper.map(assignment, AssenmentDto.class))
                          .collect(Collectors.toList());
        return new ResponseEntity<>(assignmentDto,HttpStatus.OK);
    }

    // Get assignment by ID
    public ResponseEntity<AssenmentDto> getAssignmentById(Integer id) {
        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));
        AssenmentDto assignmentDto = modelMapper.map(assignment, AssenmentDto.class);
        return new ResponseEntity<>(assignmentDto, HttpStatus.OK);
    }

    // Save assignment
    public ResponseEntity<AssenmentDto> saveAssignment(AssenmentDto assignmentDTO) {
        Assignment assignment = modelMapper.map(assignmentDTO, Assignment.class);

        if (assignmentDTO.getCourseId() != null) {
            Course course = courseRepository.findById(assignmentDTO.getCourseId())
                    .orElseThrow(() -> new CourseNotFoundException("Course not found"));
            assignment.setCourse(course);
        }

        Assignment savedAssignment = assignmentRepository.save(assignment);
        AssenmentDto savedAssignmentDto = modelMapper.map(savedAssignment, AssenmentDto.class);
        return new ResponseEntity<>(savedAssignmentDto, HttpStatus.CREATED);
    }

    // Update assignment
    public ResponseEntity<AssenmentDto> updateAssignment(Integer id, AssenmentDto assignmentDTO) {
        Assignment assignment = assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));

        assignment.setTitle(assignmentDTO.getTitle());
        assignment.setDescription(assignmentDTO.getDescription());

        Course course = courseRepository.findById(assignmentDTO.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));
        assignment.setCourse(course);

        Assignment updatedAssignment = assignmentRepository.save(assignment);
        AssenmentDto updatedAssignmentDto = modelMapper.map(updatedAssignment, AssenmentDto.class);
        return new ResponseEntity<>(updatedAssignmentDto, HttpStatus.OK);
    }

    // Delete assignment
    public ResponseEntity<String> deleteAssignment(Integer id) {
        assignmentRepository.deleteById(id);
        return new ResponseEntity<>("Assignment Deleted",HttpStatus.NO_CONTENT);
    }
}
