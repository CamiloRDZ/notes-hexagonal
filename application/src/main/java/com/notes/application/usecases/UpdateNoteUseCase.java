package com.notes.application.usecases;

import com.notes.application.dto.NoteRequestDto;
import com.notes.domain.model.Note;
import com.notes.domain.repository.NoteRepository;

import java.util.Optional;

public class UpdateNoteUseCase {

    private NoteRepository noteRepository;

    public UpdateNoteUseCase(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    public String updateNote(NoteRequestDto note) {

        Optional<Note> noteOpt = noteRepository.findById(note.idNote());

        if(noteOpt.isPresent()){
            try {
                Note noteUpdate = new Note(noteOpt.get().idNote(), note.title(), note.content(), note.creationDate());
                noteRepository.save(noteUpdate);
                return "Updated Note!";
            }catch(RuntimeException e){
                throw new RuntimeException("Error updating note");
            }
        }
        return "Note not found";
    }
}
