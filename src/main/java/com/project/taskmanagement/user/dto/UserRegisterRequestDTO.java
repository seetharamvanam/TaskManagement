package com.project.taskmanagement.user.dto;

public record UserRegisterRequestDTO(
        String userEmail,
        String password,
        String role
) {
}
