package com.notes.infrastructure.config;

import com.notes.application.usecases.CreateNoteUseCase;
import com.notes.application.usecases.DeleteNoteUseCase;
import com.notes.application.usecases.GetNotesUseCase;
import com.notes.application.usecases.UpdateNoteUseCase;
import com.notes.infrastructure.repository.JpaNoteRepositoryAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    @Bean
    public CreateNoteUseCase createNoteUseCase(JpaNoteRepositoryAdapter jpaNoteRepositoryAdapter) {
        return new CreateNoteUseCase(jpaNoteRepositoryAdapter);
    }

    @Bean
    public DeleteNoteUseCase deleteNoteUseCase(JpaNoteRepositoryAdapter jpaNoteRepositoryAdapter) {
        return new DeleteNoteUseCase(jpaNoteRepositoryAdapter);
    }

    @Bean
    public GetNotesUseCase getAllNotesUseCase(JpaNoteRepositoryAdapter jpaNoteRepositoryAdapter) {
        return new GetNotesUseCase(jpaNoteRepositoryAdapter);
    }

    @Bean
    public UpdateNoteUseCase updateNoteUseCase(JpaNoteRepositoryAdapter jpaNoteRepositoryAdapter) {
        return new UpdateNoteUseCase(jpaNoteRepositoryAdapter);
    }
}
