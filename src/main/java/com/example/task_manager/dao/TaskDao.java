package com.example.task_manager.dao;

import com.example.task_manager.entity.Task;
import java.util.List;
import org.springframework.data.repository.CrudRepository;

public interface TaskDao extends CrudRepository<Task, Long> {

  List<Task> findAllByOrderByIdAsc();
}
