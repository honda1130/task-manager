package com.example.task_manager.dto;

import com.example.task_manager.Entity.Task;
import com.example.task_manager.Entity.TaskStatus;

public record TaskDto(
    Long id,
    String content,
    TaskStatus status
) {

  public static TaskDto from(Task task) {
    return new TaskDto(
        task.id(),
        task.content(),
        task.status()
    );
  }
}
