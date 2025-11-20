package com.mithun.StudyHaven;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.eq;
import static org.mockito.Mockito.times;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.mithun.StudyHaven.dao.CourseRepo;
import com.mithun.StudyHaven.dao.VideoRepo;
import com.mithun.StudyHaven.dto.VideosDto;
import com.mithun.StudyHaven.model.Course;
import com.mithun.StudyHaven.model.Videos;
import com.mithun.StudyHaven.ServiceImpl.VideoService;

public class VideoTest {
	
	@Mock
    private VideoRepo videoRepository;

    @Mock
    private CourseRepo courseRepository;

    @Mock
    private ModelMapper modelMapper;

    @InjectMocks
    private VideoService videoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testGetAllVideos() {
        Videos video1 = new Videos();
        video1.setVideoId(1);
        video1.setVideoTitle("Video 1");
        video1.setVideoUrl("http://video1.com");

        Videos video2 = new Videos();
        video2.setVideoId(2);
        video2.setVideoTitle("Video 2");
        video2.setVideoUrl("http://video2.com");

        List<Videos> videos = Arrays.asList(video1, video2);

        when(videoRepository.findAll()).thenReturn(videos);
        when(modelMapper.map(any(Videos.class), eq(VideosDto.class)))
            .thenAnswer(invocation -> {
                Videos source = invocation.getArgument(0);
                VideosDto dto = new VideosDto();
                dto.setVideoId(source.getVideoId());
                dto.setVideoTitle(source.getVideoTitle());
                dto.setVideoUrl(source.getVideoUrl());
                return dto;
            });

        ResponseEntity<List<VideosDto>> response = videoService.getAllVideos();

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
        verify(videoRepository, times(1)).findAll();
    }
    
    @Test
    void testSaveVideo() {
        VideosDto videoDto = new VideosDto();
        videoDto.setVideoId(1);
        videoDto.setVideoTitle("Video 1");
        videoDto.setVideoUrl("http://video1.com");
        videoDto.setCourseId(1);

        Videos video = new Videos();
        video.setVideoId(1);
        video.setVideoTitle("Video 1");
        video.setVideoUrl("http://video1.com");

        Course course = new Course();
        course.setCourseId(1);
        course.setCourseTitle("Course 1");

        when(modelMapper.map(videoDto, Videos.class)).thenReturn(video);
        when(courseRepository.findById(1)).thenReturn(Optional.of(course));
        when(videoRepository.save(video)).thenReturn(video);
        when(modelMapper.map(video, VideosDto.class)).thenReturn(videoDto);

        ResponseEntity<VideosDto> response = videoService.saveVideo(videoDto);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Video 1", response.getBody().getVideoTitle());
        verify(videoRepository, times(1)).save(video);
    }
    
    @Test
    void testUpdateVideo() {
        VideosDto videoDto = new VideosDto();
        videoDto.setVideoId(1);
        videoDto.setVideoTitle("Updated Video");
        videoDto.setVideoUrl("http://updatedvideo.com");
        videoDto.setCourseId(1);

        Videos video = new Videos();
        video.setVideoId(1);
        video.setVideoTitle("Video 1");
        video.setVideoUrl("http://video1.com");

        Course course = new Course();
        course.setCourseId(1);
        course.setCourseTitle("Course 1");

        when(videoRepository.findById(1)).thenReturn(Optional.of(video));
        when(courseRepository.findById(1)).thenReturn(Optional.of(course));
        when(videoRepository.save(video)).thenReturn(video);
        when(modelMapper.map(video, VideosDto.class)).thenReturn(videoDto);

        ResponseEntity<VideosDto> response = videoService.updateVideo(1, videoDto);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Updated Video", response.getBody().getVideoTitle());
        verify(videoRepository, times(1)).findById(1);
        verify(videoRepository, times(1)).save(video);
    }
    
    @Test
    void testDeleteVideo() {
        Videos video = new Videos();
        video.setVideoId(1);
        video.setVideoTitle("Video 1");
        video.setVideoUrl("http://video1.com");

        when(videoRepository.findById(1)).thenReturn(Optional.of(video));

        ResponseEntity<String> response = videoService.deleteVideo(1);

        assertNotNull(response);
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Video Deleted", response.getBody());
        verify(videoRepository, times(1)).findById(1);
        verify(videoRepository, times(1)).deleteById(1);
    }
	}