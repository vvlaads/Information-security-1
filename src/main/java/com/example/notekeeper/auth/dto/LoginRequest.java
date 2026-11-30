package com.example.notekeeper.auth.dto;

public record LoginRequest(
        String login,
        String password) {
}
