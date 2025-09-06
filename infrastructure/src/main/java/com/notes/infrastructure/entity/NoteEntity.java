package com.notes.infrastructure.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "NOTE")
public class NoteEntity {

    @Id
    @Column(name = "ID_NOTE")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idNote;

    @Column(name = "TITLE", nullable = false)
    private String title;

    @Column(name = "CONTENT", nullable = false)
    private String content;

    @Column(name = "CREATION_DATE", nullable = false)
    private LocalDate creationDate;

}

