package com.project.taskmanagement.user.dto;

public record UserLoginRequestDTO(
        String userEmail,
        String password
) {
}
