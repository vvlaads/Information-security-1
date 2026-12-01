package com.example.notekeeper.note;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.notekeeper.note.dto.NoteResponse;
import com.example.notekeeper.user.User;
import com.example.notekeeper.user.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class NoteService {
    private final NoteRepository noteRepository;
    private final UserRepository userRepository;

    public List<NoteResponse> getNotes() {
        User user = getCurrentUser();

        return noteRepository.findAllByOwnerId(user.getId())
                .stream()
                .map(note -> new NoteResponse(
                        note.getId(),
                        note.getMessage(),
                        note.getCreatedTime()))
                .toList();
    }

    public NoteResponse addNote(String message) {
        User user = getCurrentUser();

        Note note = new Note();
        note.setOwner(user);
        note.setMessage(message);

        Note savedNote = noteRepository.save(note);

        return new NoteResponse(
                savedNote.getId(),
                savedNote.getMessage(),
                savedNote.getCreatedTime());
    }

    private User getCurrentUser() {
        String login = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        return userRepository.findByLogin(login)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}
