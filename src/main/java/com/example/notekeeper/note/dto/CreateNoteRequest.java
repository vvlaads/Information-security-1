package com.example.notekeeper.note.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateNoteRequest(
                @NotBlank @Size(max = 1000) String message) {
}