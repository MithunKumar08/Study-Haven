package com.mithun.StudyHaven.ServiceImpl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.mithun.StudyHaven.dao.CourseRepo;
import com.mithun.StudyHaven.dao.NoteRepo;
import com.mithun.StudyHaven.dto.NotesDto;
import com.mithun.StudyHaven.exception.CourseNotFoundException;
import com.mithun.StudyHaven.model.Course;
import com.mithun.StudyHaven.model.Notes;


@Service
public class NoteService {
	
	@Autowired
    private NoteRepo noteRepository;
	
	@Autowired
	private CourseRepo courseRepository;

    @Autowired
    private ModelMapper modelMapper;

    // Get all notes
    public ResponseEntity<List<NotesDto>> getAllNotes() {
        List<Notes> notes = noteRepository.findAll();
        List<NotesDto> notesDto = notes.stream()
                .map(note -> modelMapper.map(note, NotesDto.class))
                .collect(Collectors.toList());
        return new ResponseEntity<>(notesDto, HttpStatus.OK);
    }

    // Get note by ID
    public ResponseEntity<NotesDto> getNoteById(Integer id) {
        Notes note = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));
        NotesDto noteDto = modelMapper.map(note, NotesDto.class);
        return new ResponseEntity<>(noteDto, HttpStatus.OK);
    }

    // Save note
    public ResponseEntity<NotesDto> saveNote(NotesDto noteDTO) {
        Notes note = modelMapper.map(noteDTO, Notes.class);
        Notes savedNote = noteRepository.save(note);
        NotesDto savedNoteDto = modelMapper.map(savedNote, NotesDto.class);
        return new ResponseEntity<>(savedNoteDto, HttpStatus.CREATED);
    }

    // Update note
    public ResponseEntity<NotesDto> updateNote(Integer id, NotesDto noteDTO) {
        Notes note = noteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Note not found"));

        note.setNotesTitle(noteDTO.getNotesTitle());
        note.setNotesPdf(noteDTO.getNotesPdf());

        if (noteDTO.getCourseId() != null) {
            Course course = courseRepository.findById(noteDTO.getCourseId())
                    .orElseThrow(() -> new CourseNotFoundException("Course not found"));
            note.setCourse(course);
        }

        Notes updatedNote = noteRepository.save(note);
        NotesDto updatedNoteDto = modelMapper.map(updatedNote, NotesDto.class);
        return new ResponseEntity<>(updatedNoteDto, HttpStatus.OK);
    }

    // Delete note
    public ResponseEntity<String> deleteNoteById(Integer id) {
        if (noteRepository.existsById(id)) {
            noteRepository.deleteById(id);
            return new ResponseEntity<>("Note Deleted", HttpStatus.OK);
        } else {
            return new ResponseEntity<>("Note Not Found", HttpStatus.NOT_FOUND);
        }
    }
    
   
    
}
