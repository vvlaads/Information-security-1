package com.example.notekeeper.note.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record NoteResponse(
        UUID id,
        String message,
        LocalDateTime createdTime) {
}
