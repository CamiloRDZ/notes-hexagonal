package com.notes.application.usecases;

import com.notes.domain.model.Note;
import com.notes.domain.repository.NoteRepository;

import java.util.Optional;

public class DeleteNoteUseCase {

    private NoteRepository noteRepository;

    public DeleteNoteUseCase(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    public String deleteNote(Integer idNote) {
        Optional<Note> note = noteRepository.findById(idNote);
        if (note.isPresent()) {
            try {
                noteRepository.deleteById(idNote);
                return "Deleted Note!";
            }catch(Exception e){
                throw new RuntimeException("Error deleting note");
            }
        } else {
            return "Not existing note";
        }
    }
}
