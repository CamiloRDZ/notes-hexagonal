package com.notes.infrastructure;

import com.notes.application.dto.NoteRequestDto;
import com.notes.application.dto.NoteResponseDto;
import com.notes.infrastructure.entity.NoteEntity;

import java.time.LocalDate;
import java.util.List;

public class NoteProvider {

    public static List<NoteEntity> listNoteMock() {
        return List.of(
                new NoteEntity(1, "Reunión de equipo", "Anotar puntos clave de la reunión", LocalDate.now()),
                new NoteEntity(2, "Lista de compras", "Comprar leche, pan y huevos", LocalDate.now().minusDays(1)),
                new NoteEntity(3, "Ideas de proyecto", "Explorar ideas para nueva app móvil", LocalDate.now().minusDays(2)),
                new NoteEntity(4, "Tareas pendientes", "Completar el informe semanal", LocalDate.now().minusDays(3))
        );
    }

    public static NoteRequestDto newNoteMock(){
        return new NoteRequestDto(6,"Nota Diaria", "Esta es una nota diaria", LocalDate.now());
    }

    public static NoteRequestDto newNoteNullMock(){
        return new NoteRequestDto(null,null, null, null);
    }
}
