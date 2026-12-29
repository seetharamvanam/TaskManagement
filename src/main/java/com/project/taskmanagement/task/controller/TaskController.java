package com.project.taskmanagement.task.controller;

import com.project.taskmanagement.task.dto.TaskCreationRequestDTO;
import com.project.taskmanagement.task.entity.Task;
import com.project.taskmanagement.task.entity.TaskStatus;
import com.project.taskmanagement.task.service.TaskService;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Controller
@RestController
@RequestMapping("/api/tasks")
@Async
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService service){
        this.taskService = service;
    }


    @PutMapping("/{task_id}/status")
    public ResponseEntity<Void> updateTaskStatus(@PathVariable Long task_id, @RequestParam TaskStatus status){
        taskService.updateTaskStatus(task_id, status);
        return ResponseEntity.noContent().build();

    }

    @PostMapping("/create")
    public ResponseEntity<Void> createTask(@RequestBody TaskCreationRequestDTO requestDTO){
        return taskService.createTask(requestDTO);
    }

    @GetMapping()
    public ResponseEntity<List<Task>> getAllTasks(){
        List<Task> tasks = taskService.getAllTasks();
        return ResponseEntity.ok(tasks);
    }
}
