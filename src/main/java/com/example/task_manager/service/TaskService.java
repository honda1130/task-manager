package com.example.task_manager.service;

import com.example.task_manager.Entity.Task;
import com.example.task_manager.dto.TaskCreateRequest;
import com.example.task_manager.dto.TaskDto;
import com.example.task_manager.dto.TaskUpdateRequest;
import com.example.task_manager.exception.ResourceNotFoundException;
import com.example.task_manager.repository.TaskRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TaskService {

  private final TaskRepository taskRepository;

  @Transactional(readOnly = true)
  public List<TaskDto> findTasks() {
    return taskRepository.findAll().stream()
        .map(TaskDto::from)
        .toList();
  }

  @Transactional(readOnly = true)
  public TaskDto findById(Long id) {
    return TaskDto.from(findTaskById(id));
  }

  @Transactional
  public TaskDto create(TaskCreateRequest request) {
    Task task = Task.create(request.content(), request.status());
    Task savedTask = taskRepository.save(task);
    return TaskDto.from(savedTask);
  }

  @Transactional
  public TaskDto update(Long id, TaskUpdateRequest request) {
    Task existingTask = findTaskById(id);
    Task updatedTask = existingTask.update(request.content(), request.status());
    return TaskDto.from(taskRepository.save(updatedTask));
  }

  @Transactional
  public void delete(Long id) {
    Task task = findTaskById(id);
    taskRepository.deleteById(id);
  }

  private Task findTaskById(Long id) {
    return taskRepository.findById(id)
        .orElseThrow(() ->
            new ResourceNotFoundException(
                "指定されたタスクが見つかりません"
            )
        );
  }
}
