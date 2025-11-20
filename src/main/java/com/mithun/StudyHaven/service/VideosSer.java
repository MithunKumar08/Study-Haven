package com.mithun.StudyHaven.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.mithun.StudyHaven.dto.VideosDto;

public interface VideosSer {
	
	ResponseEntity<List<VideosDto>> getAllVideos();

    ResponseEntity<VideosDto> getVideoById(Integer id);

    ResponseEntity<VideosDto> saveVideo(VideosDto videoDTO);

    ResponseEntity<VideosDto> updateVideo(Integer id, VideosDto videoDTO);

    ResponseEntity<String> deleteVideo(Integer id);

}
