package com.mithun.StudyHaven.dto;

import java.time.LocalDate;

public class AssenmentDto {
	
	private int id;
	private String title;
	private String description;
	private LocalDate deadline;
	private Integer courseId;
	
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public void setCourseId(Integer courseId) {
		this.courseId = courseId;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public LocalDate getDeadline() {
		return deadline;
	}
	public void setDeadline(LocalDate deadline) {
		this.deadline = deadline;
	}
	public Integer getCourseId() {
		return courseId;
	}
	public void setCourseId1(Integer courseId) {
		this.courseId = courseId;
	}

}
