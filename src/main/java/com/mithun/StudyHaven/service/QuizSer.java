package com.mithun.StudyHaven.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.mithun.StudyHaven.dto.QuestionWrapper;
import com.mithun.StudyHaven.dto.Response;

public interface QuizSer {
	
	ResponseEntity<String> createQuiz(String category, String title);

    ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id);

    ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses);

}
