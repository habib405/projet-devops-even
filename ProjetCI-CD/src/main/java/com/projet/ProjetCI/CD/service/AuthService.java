package com.projet.ProjetCI.CD.service;

import com.projet.ProjetCI.CD.dto.AuthResponse;
import com.projet.ProjetCI.CD.dto.LoginRequest;
import com.projet.ProjetCI.CD.dto.RegisterRequest;
import com.projet.ProjetCI.CD.entity.User;
import com.projet.ProjetCI.CD.repository.UserRepository;
import com.projet.ProjetCI.CD.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new IllegalArgumentException("Email already registered: " + request.getEmail());
        }
        // Prevent self-registration as privileged roles
        if (request.getRole() == com.projet.ProjetCI.CD.entity.UserRole.ADMIN
                || request.getRole() == com.projet.ProjetCI.CD.entity.UserRole.STAFF) {
            throw new IllegalArgumentException("Cannot self-register with role: " + request.getRole()
                    + ". Only ATTENDEE and ORGANIZER are allowed.");
        }

        User user = User.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .passwordHash(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .build();

        userRepository.save(user);
        String token = jwtUtil.generateToken(user);
        return new AuthResponse(token, user.getEmail(), user.getRole().name());
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        String token = jwtUtil.generateToken(user);
        return new AuthResponse(token, user.getEmail(), user.getRole().name());
    }
}
