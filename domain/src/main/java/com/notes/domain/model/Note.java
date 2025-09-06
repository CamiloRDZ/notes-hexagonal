package com.notes.domain.model;

import java.time.LocalDate;

public record Note (Integer idNote, String title, String content, LocalDate creationDate){
}
