package com.mithun.StudyHaven.ServiceImpl;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mithun.StudyHaven.dao.AssignmentRepo;
import com.mithun.StudyHaven.dao.CourseRepo;
import com.mithun.StudyHaven.dao.NoteRepo;
import com.mithun.StudyHaven.dao.UserRepo;
import com.mithun.StudyHaven.dao.VideoRepo;
import com.mithun.StudyHaven.dto.CourseDto;
import com.mithun.StudyHaven.dto.VideosDto;
import com.mithun.StudyHaven.exception.CourseNotFoundException;
import com.mithun.StudyHaven.exception.VideosNotFoundException;
import com.mithun.StudyHaven.dto.NotesDto;
import com.mithun.StudyHaven.model.Assignment;
import com.mithun.StudyHaven.model.Course;
import com.mithun.StudyHaven.model.Videos;
import com.mithun.StudyHaven.model.Notes;
import com.mithun.StudyHaven.model.User;

@Service
public class CourseService {
    
	@Autowired
    private CourseRepo courseRepository;
	
	@Autowired
	private UserRepo userRepository;
	
	@Autowired
	private AssignmentRepo assignmentRepository;
	
	@Autowired
	private NoteRepo notesRepository;
	
	@Autowired
	private VideoRepo videoRepository;
	

    @Autowired
    private ModelMapper modelMapper;

    // Get all courses
    public ResponseEntity<List<CourseDto>> getAllCourses() {
        List<Course> courses = courseRepository.findAll();
        List<CourseDto> courseDtos = courses.stream()
                .map(course -> modelMapper.map(course, CourseDto.class))
                .collect(Collectors.toList());
        return new ResponseEntity<>(courseDtos, HttpStatus.OK);
    }

    // Get course by ID
    public ResponseEntity<CourseDto> getCourseById(Integer id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException("Course not found"));
        CourseDto courseDto = modelMapper.map(course, CourseDto.class);
        return new ResponseEntity<>(courseDto, HttpStatus.OK);
    }

    // Save course
    public ResponseEntity<CourseDto> saveCourse(CourseDto courseDTO) {
        Course course = modelMapper.map(courseDTO, Course.class);

        // Set default values for optional fields if not provided
        if (courseDTO.getVideo() == null) {
            course.setVideo(new ArrayList<>());
        }
        if (courseDTO.getNotes() == null) {
            course.setNotes(new ArrayList<>());
        }
        if (courseDTO.getAssignments() == null) {
            course.setAssignments(new ArrayList<>());
        }

        Course savedCourse = courseRepository.save(course);
        CourseDto savedCourseDto = modelMapper.map(savedCourse, CourseDto.class);
        return new ResponseEntity<>(savedCourseDto, HttpStatus.CREATED);
    }

    // Update course
    public ResponseEntity<CourseDto> updateCourse(Integer id, CourseDto courseDTO) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new CourseNotFoundException("Course not found"));

        course.setCourseTitle(courseDTO.getCourseTitle());
        course.setCourseDescription(courseDTO.getCourseDescription());

        // Update videos
        if (courseDTO.getVideo() != null) {
            List<Videos> videos = courseDTO.getVideo().stream()
                .map(videoDto -> {
                    Videos video = videoRepository.findById(videoDto.getVideoId())
                        .orElseThrow(() -> new VideosNotFoundException("Video not found"));
                    video.setCourse(course); // Set the course
                    return video;
                })
                .collect(Collectors.toList());
            course.setVideo(videos);
        }

        // Update notes
        if (courseDTO.getNotes() != null) {
            List<Notes> notes = courseDTO.getNotes().stream()
                .map(notesDto -> {
                    Notes note = notesRepository.findById(notesDto.getNotesId())
                        .orElseThrow(() -> new RuntimeException("Notes not found"));
                    note.setCourse(course); // Set the course
                    return note;
                })
                .collect(Collectors.toList());
            course.setNotes(notes);
        }

        // Update assignments
        if (courseDTO.getAssignments() != null) {
            List<Assignment> assignments = courseDTO.getAssignments().stream()
                .map(assignmentDto -> {
                    Assignment assignment = assignmentRepository.findById(assignmentDto.getId())
                        .orElseThrow(() -> new RuntimeException("Assignment not found"));
                    assignment.setCourse(course); // Set the course
                    return assignment;
                })
                .collect(Collectors.toList());
            course.setAssignments(assignments);
        }

        Course updatedCourse = courseRepository.save(course);
        CourseDto updatedCourseDto = modelMapper.map(updatedCourse, CourseDto.class);
        return new ResponseEntity<>(updatedCourseDto, HttpStatus.OK);
    }

    // Delete course
    public ResponseEntity<String> deleteCourse(Integer id) {
        courseRepository.deleteById(id);
        return new ResponseEntity<>("Course Deleted",HttpStatus.NO_CONTENT);
    }


}