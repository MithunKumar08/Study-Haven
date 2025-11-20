package com.mithun.StudyHaven.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.mithun.StudyHaven.model.Question;

public interface QuestionSer {
	
	ResponseEntity<List<Question>> getAllQuestions();

    ResponseEntity<List<Question>> getQuestionsByCategory(String category);

    ResponseEntity<String> addQuestion(List<Question> question);

}
