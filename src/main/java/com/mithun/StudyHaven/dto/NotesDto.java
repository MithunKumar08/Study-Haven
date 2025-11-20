package com.mithun.StudyHaven.dto;

import jakarta.validation.constraints.NotEmpty;

public class NotesDto {
	private int notesId;
	@NotEmpty(message="NotesTitle should not be EMPTY")
	private String notesTitle;
	@NotEmpty(message="NotesPdf should not be EMPTY")
	private String notesPdf;
	private Integer courseId;
	
	 public NotesDto() {}

	    public NotesDto(int notesId, String notesTitle, String notesPdf, Integer courseId) {
	        this.notesId = notesId;
	        this.notesTitle = notesTitle;
	        this.notesPdf = notesPdf;
	        this.courseId = courseId;
	    }
	

	public Integer getCourseId() {
		return courseId;
	}

	public void setCourseId(Integer courseId) {
		this.courseId = courseId;
	}

	public int getNotesId() {
		return notesId;
	}

	public void setNotesId(int notesId) {
		this.notesId = notesId;
	}

	public String getNotesTitle() {
		return notesTitle;
	}

	public void setNotesTitle(String notesTitle) {
		this.notesTitle = notesTitle;
	}

	public String getNotesPdf() {
		return notesPdf;
	}

	public void setNotesPdf(String notesPdf) {
		this.notesPdf = notesPdf;
	}

	

}
