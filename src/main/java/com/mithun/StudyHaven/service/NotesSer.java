package com.mithun.StudyHaven.service;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.mithun.StudyHaven.dto.NotesDto;

public interface NotesSer {
	
	ResponseEntity<List<NotesDto>> getAllNotes();

    ResponseEntity<NotesDto> getNoteById(Integer id);

    ResponseEntity<NotesDto> saveNote(NotesDto noteDTO);

    ResponseEntity<NotesDto> updateNote(Integer id, NotesDto noteDTO);

    ResponseEntity<String> deleteNote(Integer id);

}
