package com.mithun.StudyHaven.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mithun.StudyHaven.dto.VideosDto;
import com.mithun.StudyHaven.ServiceImpl.VideoService;


@RestController
@RequestMapping("videos")
public class VideoController {
	
	@Autowired
    private VideoService videoService;

    @GetMapping("getall")
    public ResponseEntity<List<VideosDto>> getAllVideos() {
        return videoService.getAllVideos();
    }

    @GetMapping("get/{id}")
    public ResponseEntity<VideosDto> getVideoById(@PathVariable int id) {
        return videoService.getVideoById(id);
    }

    @PostMapping("add")
    public ResponseEntity<VideosDto> createVideo(@RequestBody VideosDto videoDTO) {
        return videoService.saveVideo(videoDTO);
    }

    @PutMapping("update/{id}")
    public ResponseEntity<VideosDto> updateVideo(@PathVariable int id, @RequestBody VideosDto videoDTO) {
        return videoService.updateVideo(id, videoDTO);
    }

    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteVideo(@PathVariable int id) {
       return videoService.deleteVideo(id);
    }

}
