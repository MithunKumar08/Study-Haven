package com.mithun.StudyHaven.dto;

import java.util.*;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class CourseDto {
	private int courseId;
	@NotEmpty(message="CourseTitle should not be EMPTY")
	private String courseTitle;
	private String courseDescription;
//	private int userId;
	
	private List<VideosDto> video;
	private List<NotesDto> notes ;
	private List<AssenmentDto> assignments;
	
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
//	public int getUserId() {
//		return userId;
//	}
//	public void setUserId(int userId) {
//		this.userId = userId;
//	}
	public List<VideosDto> getVideo() {
		return video;
	}
	public void setVideo(List<VideosDto> video) {
		this.video = video;
	}
	public List<NotesDto> getNotes() {
		return notes;
	}
	public void setNotes(List<NotesDto> notes) {
		this.notes = notes;
	}
	public List<AssenmentDto> getAssignments() {
		return assignments;
	}
	public void setAssignments(List<AssenmentDto> assignments) {
		this.assignments = assignments;
	}
	
	

}