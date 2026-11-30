package com.example.notekeeper.note;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.notekeeper.note.dto.NoteResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NoteService {
    private final NoteRepository noteRepository;

    public List<NoteResponse> getNotes() {
        return List.of();
    }

    public NoteResponse addNote(String message) {
        return null;
    }
}
