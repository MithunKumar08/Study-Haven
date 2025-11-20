package com.mithun.StudyHaven.model;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="videos")
public class Videos {

		
		@Id
		@Column(name="videos_id",nullable=false)
		@GeneratedValue(strategy=GenerationType.IDENTITY)
		private int videoId;
		
		@Column(name="videos_title")
		private String videoTitle;
		
		@Column(name="videos_url")
		private String videoUrl;
		
		@ManyToOne(cascade = CascadeType.ALL)
	    @JoinColumn(name = "course_id")
	    @JsonBackReference
	    private Course course;
		
		


		public Course getCourse() {
			return course;
		}

		public void setCourse(Course course) {
			this.course = course;
		}

		public int getVideoId() {
			return videoId;
		}

		public void setVideoId(int videoId) {
			this.videoId = videoId;
		}

		public String getVideoTitle() {
			return videoTitle;
		}

		public void setVideoTitle(String videoTitle) {
			this.videoTitle = videoTitle;
		}

		public String getVideoUrl() {
			return videoUrl;
		}

		public void setVideoUrl(String videoUrl) {
			this.videoUrl = videoUrl;
		}


}
