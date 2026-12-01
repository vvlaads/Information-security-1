package com.example.notekeeper.auth.dto;

public record LoginResponse(
                String accessToken,
                String tokenType) {
}