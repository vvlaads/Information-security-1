package com.example.notekeeper.note;

import org.springframework.web.bind.annotation.RestController;

import com.example.notekeeper.note.dto.CreateNoteRequest;
import com.example.notekeeper.note.dto.NoteResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/notes")
public class NoteController {
    private final NoteService noteService;

    @GetMapping
    public List<NoteResponse> getNotes() {
        return noteService.getNotes();
    }

    @PostMapping
    public NoteResponse addNote(@Valid @RequestBody CreateNoteRequest request) {
        return noteService.addNote(request.message());
    }
}
