package com.project.taskmanagement.task.dto;

import com.project.taskmanagement.task.entity.TaskStatus;
import lombok.NonNull;

import java.time.LocalDate;

public record TaskCreationRequestDTO(
        @NonNull
        String taskTitle,
        @NonNull
        String taskDescription,
        @NonNull
        TaskStatus taskStatus,
        @NonNull
        LocalDate dueDate
) {
}
