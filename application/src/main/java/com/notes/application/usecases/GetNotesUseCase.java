package com.notes.application.usecases;

import com.notes.application.dto.NoteResponseDto;
import com.notes.domain.model.Note;
import com.notes.domain.repository.NoteRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class GetNotesUseCase {

    private NoteRepository noteRepository;

    public GetNotesUseCase(NoteRepository noteRepository) {
        this.noteRepository = noteRepository;
    }

    public NoteResponseDto getNote(Integer idNote) {
        Optional<Note> noteOpt = noteRepository.findById(idNote);
        if (noteOpt.isPresent()) {
            Note note = noteOpt.get();
            return new NoteResponseDto(note.idNote(), note.title(), note.content(), note.creationDate());
        }
        return null;
    }

    public List<NoteResponseDto> getAllNotes() {
        return noteRepository.findAll().stream()
                .map(n -> new NoteResponseDto(n.idNote(),n.title(),n.content(),n.creationDate()))
                .collect(Collectors.toList());
    }


}
