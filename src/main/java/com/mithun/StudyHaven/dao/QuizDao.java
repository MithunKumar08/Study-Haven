package com.mithun.StudyHaven.dao;


import org.springframework.data.jpa.repository.JpaRepository;

import com.mithun.StudyHaven.model.Quiz;

public interface QuizDao extends JpaRepository<Quiz,Integer> {
}
