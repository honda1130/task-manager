package com.example.task_manager.controller;

import com.example.task_manager.dto.TaskCreateRequest;
import com.example.task_manager.dto.TaskDto;
import com.example.task_manager.dto.TaskUpdateRequest;
import com.example.task_manager.service.TaskService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

  private final TaskService taskService;

  @GetMapping
  public List<TaskDto> findTasks() {
    return taskService.findTasks();
  }

  @GetMapping("/{id}")
  public TaskDto findById(@PathVariable @Min(1) Long id) {
    return taskService.findById(id);
  }

  @PostMapping
  @ResponseStatus(HttpStatus.CREATED)
  public TaskDto create(@RequestBody @Valid TaskCreateRequest request) {
    return taskService.create(request);
  }

  @PutMapping("/{id}")
  public TaskDto update(
      @PathVariable @Min(1) Long id,
      @RequestBody @Valid TaskUpdateRequest request) {
    return taskService.update(id, request);
  }

  @DeleteMapping("/{id}")
  @ResponseStatus(HttpStatus.NO_CONTENT)
  public void delete(@PathVariable @Min(1) Long id) {
    taskService.delete(id);
  }

}
