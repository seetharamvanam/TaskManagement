package com.project.taskmanagement.task.exception;

public class TaskNotFound extends RuntimeException {
  public TaskNotFound(String message) {
    super(message);
  }
}
