package com.mithun.StudyHaven.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name="notes")
@Data
public class Notes {
		
		@Id
		@Column(name="notes_id",nullable=false)
		@GeneratedValue(strategy=GenerationType.IDENTITY)
		private int notesId;
		
		@Column(name="notes_title")
	    private String notesTitle;
	    
	    @Column(name="notes_pdf")
	    private String notesPdf;
	    
	    @ManyToOne
	    private Course course;
		
		

		public Course getCourse() {
			return course;
		}

		public void setCourse(Course course) {
			this.course = course;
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
