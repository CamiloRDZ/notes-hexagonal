package com.notes.application.dto;

import java.time.LocalDate;

public record NoteRequestDto(Integer idNote, String title, String content, LocalDate creationDate) {
}
