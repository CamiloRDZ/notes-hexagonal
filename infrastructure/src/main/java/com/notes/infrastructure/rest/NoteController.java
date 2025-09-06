package com.notes.infrastructure.rest;

import com.notes.application.dto.NoteRequestDto;
import com.notes.application.dto.NoteResponseDto;
import com.notes.application.usecases.CreateNoteUseCase;
import com.notes.application.usecases.DeleteNoteUseCase;
import com.notes.application.usecases.GetNotesUseCase;
import com.notes.application.usecases.UpdateNoteUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Tag(name = "Note", description = "Controller for note")
@RestController
@RequestMapping({"/api/note"})
@PreAuthorize("denyAll()")
public class NoteController {

    private CreateNoteUseCase createNoteUseCase;
    private DeleteNoteUseCase deleteNoteUseCase;
    private GetNotesUseCase getNotesUseCase;
    private UpdateNoteUseCase updateNoteUseCase;

    public NoteController(CreateNoteUseCase createNoteUseCase, DeleteNoteUseCase deleteNoteUseCase, GetNotesUseCase getNotesUseCase,
                          UpdateNoteUseCase updateNoteUseCase) {
        this.createNoteUseCase = createNoteUseCase;
        this.deleteNoteUseCase = deleteNoteUseCase;
        this.getNotesUseCase = getNotesUseCase;
        this.updateNoteUseCase = updateNoteUseCase;
    }

    @PostMapping
    @PreAuthorize("hasAuthority('CREATE')")
    @Operation(summary = "Create note", description = "Service for creating notes")
    public ResponseEntity<String> createNote(@RequestBody @Valid NoteRequestDto note){
        return ResponseEntity.status(HttpStatus.CREATED).body(createNoteUseCase.createNote(note));
    }

    @GetMapping
    @PreAuthorize("hasAuthority('READ')")
    public ResponseEntity<NoteResponseDto> getNote(@RequestParam(name = "idNote") int idNote){
        return ResponseEntity.status(HttpStatus.OK).body(getNotesUseCase.getNote(idNote));
    }

    @GetMapping("/allNotes")
    @PreAuthorize("hasAuthority('READ')")
    public ResponseEntity<List<NoteResponseDto>> getAllNotes(){
        return ResponseEntity.status(HttpStatus.OK).body(getNotesUseCase.getAllNotes());
    }

    @PutMapping
    @PreAuthorize("hasAuthority('CREATE')")
    public ResponseEntity<String> updateNote(@RequestBody @Valid NoteRequestDto note){
        return ResponseEntity.status(HttpStatus.OK).body(updateNoteUseCase.updateNote(note));
    }

    @DeleteMapping
    @PreAuthorize("hasAuthority('CREATE')")
    @Operation(summary = "Delete note", description = "Service for deleting notes")
    public ResponseEntity<String> deteleNote(@RequestParam(name = "idNote") int idNote){
        return ResponseEntity.status(HttpStatus.OK).body(deleteNoteUseCase.deleteNote(idNote));
    }


}