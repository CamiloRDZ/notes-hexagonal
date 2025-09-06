package com.notes.infrastructure.rest;


import com.notes.application.dto.NoteRequestDto;
import com.notes.application.usecases.CreateNoteUseCase;
import com.notes.infrastructure.NoteProvider;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class NoteControllerTest {

    @Mock
    private CreateNoteUseCase createNoteUseCase;

    @InjectMocks
    NoteController noteController;

    @Test
    public void dadoUnaNotaEntoncesCrear(){
        // Given
        NoteRequestDto noteDto = NoteProvider.newNoteMock();
        // When
        when(createNoteUseCase.createNote(any(NoteRequestDto.class))).thenReturn("Created Note!");
        ResponseEntity<String> response = noteController.createNote(noteDto);
        // Then
        assertNotNull(response);
        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("Created Note!", response.getBody());
    }

    @Test
    public void dadoUnaNotaEnBlancoEntoncesErrorRuntimeExeption(){

        NoteRequestDto noteRequestDto = NoteProvider.newNoteMock();

        when(createNoteUseCase.createNote(any(NoteRequestDto.class)))
                .thenThrow(new RuntimeException());

        assertThrows(RuntimeException.class, ()-> noteController.createNote(noteRequestDto));
    }
}
