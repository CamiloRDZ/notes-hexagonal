package com.notes.infrastructure.repository;

import com.notes.infrastructure.entity.NoteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaNoteRepository extends JpaRepository<NoteEntity, Integer> {
}
