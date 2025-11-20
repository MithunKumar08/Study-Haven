package com.mithun.StudyHaven.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mithun.StudyHaven.dto.NotesDto;

import jakarta.validation.Valid;

import com.mithun.StudyHaven.ServiceImpl.NoteService;



@RestController
@RequestMapping("notes")
public class NoteController {
	
	@Autowired
    private NoteService noteService;

    @GetMapping("getall")
    public ResponseEntity<List<NotesDto>> getAllNotes() {
        return noteService.getAllNotes();
    }

    @GetMapping("get/{id}")
    public ResponseEntity<NotesDto> getNoteById(@PathVariable int id) {
        return noteService.getNoteById(id);
    }

    @PostMapping("add")
    public ResponseEntity<NotesDto> createNote(@Valid @RequestBody NotesDto noteDTO) {
        return noteService.saveNote(noteDTO);
    }

    @PutMapping("update/{id}")
    public ResponseEntity<NotesDto> updateNote(@PathVariable int id, @Valid @RequestBody NotesDto noteDTO) {
        return noteService.updateNote(id, noteDTO);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteNote(@PathVariable int id) {
        return noteService.deleteNoteById(id);
    }

}
