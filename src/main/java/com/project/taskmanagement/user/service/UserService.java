package com.project.taskmanagement.user.service;

import com.project.taskmanagement.user.dto.UserLoginRequestDTO;
import com.project.taskmanagement.user.dto.UserRegisterRequestDTO;
import com.project.taskmanagement.user.entity.User;
import com.project.taskmanagement.user.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.Map;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder, JwtService service) {
        this.userRepository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = service;
    }

    public ResponseEntity<Map<String, String>> registerUser(UserRegisterRequestDTO requestDTO) {
        String refactoredEmail = requestDTO.userEmail().trim().toLowerCase(Locale.ROOT);
        if (userRepository.existsByuserEmail(refactoredEmail)) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of(
                            "message", "User already exists with this email",
                            "email", refactoredEmail
                    ));
        }
        LocalDateTime timeStamp = LocalDateTime.now();
        User user = User.builder().userEmail(refactoredEmail)
                .hashedPassword(passwordEncoder.encode(requestDTO.password()))
                .createdAt(timeStamp)
                .updatedAt(timeStamp)
                .role(requestDTO.role())
                .build();
        userRepository.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "message", "User created successfully",
                "email", refactoredEmail));
    }

    public ResponseEntity<Map<String, String>> login(UserLoginRequestDTO loginRequestDTO) {
        String normalizedEmail = loginRequestDTO.userEmail().trim().toLowerCase(Locale.ROOT);
        if (userRepository.existsByuserEmail(normalizedEmail)) {
            User registeredUser = userRepository.findByuserEmail(normalizedEmail);
            if (passwordEncoder.matches(loginRequestDTO.password(), registeredUser.getHashedPassword())) {
                String jwtToken = jwtService.generateToken(Map.of("role", registeredUser.getRole()), normalizedEmail);
                return ResponseEntity.status(HttpStatus.OK).body(
                        Map.of(
                                "token", jwtToken,
                                "message", "Successfully logged in!"
                        )
                );
            }
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "Invalid email or password!"));
    }
}

