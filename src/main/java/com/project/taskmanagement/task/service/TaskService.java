package com.project.taskmanagement.task.service;

import com.project.taskmanagement.task.dto.TaskCreationRequestDTO;
import com.project.taskmanagement.task.entity.Task;
import com.project.taskmanagement.task.entity.TaskStatus;
import com.project.taskmanagement.task.exception.IllegalTransitionException;
import com.project.taskmanagement.task.exception.TaskNotFoundException;
import com.project.taskmanagement.task.repository.TaskRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository repository){
        this.taskRepository = repository;
    }

    public void updateTaskStatus(Long taskId, TaskStatus newStatus){
        Task retrievedTask = taskRepository.getReferenceById(taskId);
        if(retrievedTask == null){
            throw new TaskNotFoundException("Task does not exist with provided task ID");
        }
        validateTaskTransition(retrievedTask.getTaskStatus(), newStatus);
        retrievedTask.setTaskStatus(newStatus);
        taskRepository.save(retrievedTask);
    }

    private void validateTaskTransition(TaskStatus taskStatus, TaskStatus newStatus) {
        if(taskStatus == TaskStatus.REVIEW && newStatus == TaskStatus.TODO){
            throw new IllegalTransitionException("Cannot change status from REVIEW -> TODO");
        } else if(taskStatus == TaskStatus.IN_PROGRESS && newStatus == TaskStatus.TODO){
            throw new IllegalTransitionException("Cannot change status from IN_PROGRESS -> TODO");
        } else if(taskStatus == TaskStatus.HOLD && newStatus == TaskStatus.TODO){
            throw new IllegalTransitionException("Cannot change status from HOLD -> TODO");
        } else if(taskStatus == TaskStatus.DONE && newStatus == TaskStatus.TODO){
            throw new IllegalTransitionException("Cannot change status from DONE -> TODO");
        } else if(taskStatus == TaskStatus.DONE && newStatus == TaskStatus.HOLD){
            throw new IllegalTransitionException("Cannot change status from DONE -> HOLD");
        } else if(taskStatus == TaskStatus.DONE && newStatus == TaskStatus.REVIEW){
            throw new IllegalTransitionException("Cannot change status from DONE -> REVIEW");
        } else if(taskStatus == TaskStatus.DONE && newStatus == TaskStatus.IN_PROGRESS){
            throw new IllegalTransitionException("Cannot change status from DONE -> IN_PROGRESS");
        }
    }

    public ResponseEntity<Void> createTask(TaskCreationRequestDTO requestDTO){
        Task newTask = Task.builder().taskTitle(requestDTO.taskTitle())
                .taskDescription(requestDTO.taskDescription())
                .taskStatus(requestDTO.taskStatus())
                .dueDate(requestDTO.dueDate())
                .createdAt(LocalDateTime.now())
                .build();
        taskRepository.save(newTask);
        return ResponseEntity.noContent().build();
    }

    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }
}
