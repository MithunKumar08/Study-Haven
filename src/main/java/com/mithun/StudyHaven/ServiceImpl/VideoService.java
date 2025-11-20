package com.mithun.StudyHaven.ServiceImpl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mithun.StudyHaven.dao.CourseRepo;
import com.mithun.StudyHaven.dao.VideoRepo;
import com.mithun.StudyHaven.dto.VideosDto;
import com.mithun.StudyHaven.exception.CourseNotFoundException;
import com.mithun.StudyHaven.exception.VideosNotFoundException;
import com.mithun.StudyHaven.model.Course;
import com.mithun.StudyHaven.model.Videos;



@Service
public class VideoService {
	
	@Autowired
    private VideoRepo videoRepository;
	
	@Autowired
	private CourseRepo courseRepository;

    @Autowired
    private ModelMapper modelMapper;

    public ResponseEntity<List<VideosDto>> getAllVideos() {
        List<Videos> videos = videoRepository.findAll();
        List<VideosDto> videoDto = videos.stream()
                     .map(video -> modelMapper.map(video, VideosDto.class))
                     .collect(Collectors.toList());
        return new ResponseEntity<>(videoDto,HttpStatus.OK);
    }

    public ResponseEntity<VideosDto> getVideoById(Integer id) {
        Videos video = videoRepository.findById(id)
                .orElseThrow(() -> new VideosNotFoundException("Video not found"));
        VideosDto videoDto = modelMapper.map(video, VideosDto.class);
        return ResponseEntity.ok(videoDto);
    }

    public ResponseEntity<VideosDto> saveVideo(VideosDto videoDTO) {
        Videos video = modelMapper.map(videoDTO, Videos.class);
        if (videoDTO.getCourseId() != null) {
            Course course = courseRepository.findById(videoDTO.getCourseId())
                    .orElseThrow(() -> new CourseNotFoundException("Course not found"));
            video.setCourse(course);
        }
        Videos savedVideo = videoRepository.save(video);
        VideosDto videoDto = modelMapper.map(savedVideo, VideosDto.class);
        return new ResponseEntity<>(videoDto,HttpStatus.OK);
    }

    public ResponseEntity<VideosDto> updateVideo(Integer id, VideosDto videoDTO) {

        System.out.println("Updating video with ID: " + id);

        Videos video = videoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video not found"));

        video.setVideoTitle(videoDTO.getVideoTitle());
        video.setVideoUrl(videoDTO.getVideoUrl());

        // Fetch the course entity using courseId from the DTO
        Course course = courseRepository.findById(videoDTO.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));
        video.setCourse(course);

        Videos updatedVideo = videoRepository.save(video);
        VideosDto videoDto = modelMapper.map(updatedVideo, VideosDto.class);
        return new ResponseEntity<>(videoDto, HttpStatus.OK);
    }

    public ResponseEntity<String> deleteVideo(Integer id) {
        Optional<Videos> video = videoRepository.findById(id);
        if (video.isPresent()) {
            videoRepository.deleteById(id);
            return new ResponseEntity<>("Video Deleted", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Video Not Found", HttpStatus.NOT_FOUND);
        }
    }

}
