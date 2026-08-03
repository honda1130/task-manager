package com.example.task_manager.repository;

import com.example.task_manager.Entity.Task;
import com.example.task_manager.dao.TaskDao;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class TaskRepository {

  private final TaskDao taskDao;

  public List<Task> findAll() {
    return taskDao.findAllByOrderByIdAsc();
  }

  public Optional<Task> findById(Long id) {
    return taskDao.findById(id);
  }

  public Task save(Task task) {
    return taskDao.save(task);
  }

  public void deleteById(Long id) {
    taskDao.deleteById(id);
  }
}