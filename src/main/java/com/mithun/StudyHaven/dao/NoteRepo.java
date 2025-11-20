package com.mithun.StudyHaven.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mithun.StudyHaven.model.Notes;



@Repository
public interface NoteRepo extends JpaRepository<Notes, Integer>{

}
