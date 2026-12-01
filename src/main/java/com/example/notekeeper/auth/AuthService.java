package com.example.notekeeper.auth;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.notekeeper.auth.dto.LoginResponse;
import com.example.notekeeper.security.JwtService;
import com.example.notekeeper.user.User;
import com.example.notekeeper.user.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public LoginResponse register(String login, String password) {
        if (userRepository.findByLogin(login).isPresent()) {
            throw new RuntimeException("Login already exists");
        }

        User user = new User();
        user.setLogin(login);
        user.setPasswordHash(passwordEncoder.encode(password));

        userRepository.save(user);

        String token = jwtService.generateToken(user.getLogin());

        return new LoginResponse(token, "Bearer");
    }

    public LoginResponse login(String login, String password) {
        User user = userRepository.findByLogin(login)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            throw new RuntimeException("Invalid password");
        }

        String token = jwtService.generateToken(user.getLogin());

        return new LoginResponse(token, "Bearer");
    }
}
