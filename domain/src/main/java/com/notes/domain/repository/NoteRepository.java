package com.notes.domain.repository;

import com.notes.domain.model.Note;

import java.util.List;
import java.util.Optional;

public interface NoteRepository {

    Note save(Note note);
    Optional<Note> findById(Integer id);
    List<Note> findAll();
    void deleteById(Integer id);

}

