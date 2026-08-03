package com.example.task_manager.Entity;

import java.time.LocalDateTime;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("tasks")
public record Task(
    @Id
    Long id,
    String content,
    TaskStatus status,
    LocalDateTime createdAt,
    LocalDateTime updatedAt) {

  public static Task create(String content, TaskStatus status) {
    LocalDateTime now = LocalDateTime.now();
    return new Task(null, content, status, now, now);
  }

  public Task update(String content, TaskStatus status) {
    return new Task(this.id, content, status, this.createdAt, LocalDateTime.now());
  }
}
