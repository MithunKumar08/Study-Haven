package com.mithun.StudyHaven.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mithun.StudyHaven.model.Videos;



@Repository
public interface VideoRepo extends JpaRepository<Videos, Integer>{

}
