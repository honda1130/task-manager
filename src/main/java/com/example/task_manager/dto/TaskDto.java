package com.example.task_manager.dto;

import com.example.task_manager.entity.Task;
import com.example.task_manager.entity.TaskStatus;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.time.LocalDateTime;

public record TaskDto(
    Long id,
    String content,
    TaskStatus status,
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    LocalDateTime createdAt,
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    LocalDateTime updatedAt
) {

  public static TaskDto from(Task task) {
    return new TaskDto(
        task.id(),
        task.content(),
        task.status(),
        task.createdAt(),
        task.updatedAt()
    );
  }
}
