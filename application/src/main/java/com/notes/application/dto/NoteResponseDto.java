package com.notes.application.dto;

import java.time.LocalDate;

public record NoteResponseDto(Integer idNote, String title, String content, LocalDate creationDate) {
}
