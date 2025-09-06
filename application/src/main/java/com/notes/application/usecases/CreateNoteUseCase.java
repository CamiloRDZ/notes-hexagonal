package com.notes.application.usecases;

import com.notes.application.dto.NoteRequestDto;
import com.notes.application.dto.NoteResponseDto;
import com.notes.domain.model.Note;
import com.notes.domain.repository.NoteRepository;

public class CreateNoteUseCase {

    private NoteRepository noteRepository;

    public CreateNoteUseCase(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    public String createNote(NoteRequestDto noteRequest) {
        try {
            noteRepository.save(new Note(null, noteRequest.title(), noteRequest.content(), noteRequest.creationDate()));
            return "Created Note!";
        }catch(RuntimeException e){
            throw new RuntimeException("Error creating note");
        }
    }
}
