package com.mithun.StudyHaven.model;

import java.util.*;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="Courses")
public class Course {
		
	  @Id
	    @Column(name="course_id", nullable=false)
	    @GeneratedValue(strategy=GenerationType.IDENTITY)
	    private int courseId;
	    
	    @Column(name="course_title")
	    private String courseTitle;
	    


		@Column(name="course_description")
	    private String courseDescription;
	    
		@ManyToMany(mappedBy = "courses")
	    @JsonIgnore
	    private List<User> users = new ArrayList<>();
	   

		@OneToMany(mappedBy="course", fetch = FetchType.EAGER)
	    @JsonManagedReference
	    private List<Videos> video = new ArrayList<>();
	    
	    @OneToMany(mappedBy="course", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	    @JsonManagedReference
	    private List<Notes> notes = new ArrayList<>();
	    
	    @OneToMany(mappedBy="course", fetch = FetchType.EAGER, cascade = CascadeType.ALL)
	    @JsonManagedReference
	    private List<Assignment> assignments = new ArrayList<>();

	    // Getters and setters
	    public int getCourseId() {
	        return courseId;
	    }

	    public void setCourseId(int courseId) {
	        this.courseId = courseId;
	    }

	    public String getCourseTitle() {
	        return courseTitle;
	    }

	    public void setCourseTitle(String courseTitle) {
	        this.courseTitle = courseTitle;
	    }

	    public String getCourseDescription() {
	        return courseDescription;
	    }

	    public void setCourseDescription(String courseDescription) {
	        this.courseDescription = courseDescription;
	    }

	    public List<User> getUsers() {
			return users;
		}

		public void setUsers(List<User> users) {
			this.users = users;
		}



		public List<Videos> getVideo() {
	        return video;
	    }

	    public void setVideo(List<Videos> video) {
	        this.video = video;
	    }

	    public List<Notes> getNotes() {
	        return notes;
	    }

	    public void setNotes(List<Notes> notes) {
	        this.notes = notes;
	    }

	    public List<Assignment> getAssignments() {
	        return assignments;
	    }

	    public void setAssignments(List<Assignment> assignments) {
	        this.assignments = assignments;
	    }
	}