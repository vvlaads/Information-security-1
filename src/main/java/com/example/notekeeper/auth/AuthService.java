package com.example.notekeeper.auth;

import org.springframework.stereotype.Service;

import com.example.notekeeper.auth.dto.LoginResponse;
import com.example.notekeeper.user.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;

    public LoginResponse login(String login, String password) {
        return null;
    }
}
