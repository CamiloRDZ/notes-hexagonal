package com.notes.infrastructure.repository;

import com.notes.domain.model.Note;
import com.notes.domain.repository.NoteRepository;
import com.notes.infrastructure.entity.NoteEntity;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class JpaNoteRepositoryAdapter implements NoteRepository {

    private JpaNoteRepository jpaNoteRepository;

    public JpaNoteRepositoryAdapter(JpaNoteRepository jpaNoteRepository) {
        this.jpaNoteRepository = jpaNoteRepository;
    }

    @Override
    public Note save(Note note) {

        NoteEntity noteEntity = new NoteEntity();

        if(note.idNote() == null) {
            noteEntity = new NoteEntity(null,note.title(),note.content(), LocalDate.now());
        } else {
            noteEntity = new NoteEntity(note.idNote(),note.title(),note.content(), LocalDate.now());
        }

        NoteEntity noteEntitySaved = jpaNoteRepository.save(noteEntity);
        return new Note(noteEntitySaved.getIdNote(),noteEntitySaved.getTitle(),noteEntitySaved.getContent(),LocalDate.now());
    }

    @Override
    public Optional<Note> findById(Integer id) {
        Optional<NoteEntity> noteEntityOpt = jpaNoteRepository.findById(id);
        if (noteEntityOpt.isPresent()) {
            NoteEntity noteEntity = noteEntityOpt.get();
            return Optional.of(new Note(noteEntity.getIdNote(), noteEntity.getTitle(), noteEntity.getContent(), noteEntity.getCreationDate()));
        }
        return Optional.empty();
    }

    @Override
    public List<Note> findAll() {
        List<NoteEntity> listNoteEntity = jpaNoteRepository.findAll();
        List<Note> listaNotes =
                listNoteEntity.stream()
                        .map(n -> new Note(n.getIdNote(), n.getTitle(), n.getContent(), n.getCreationDate())).collect(Collectors.toList());
        return listaNotes;
    }

    @Override
    public void deleteById(Integer idNote) {
        jpaNoteRepository.deleteById(idNote);
    }
}
