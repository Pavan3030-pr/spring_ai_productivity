package com.prathu.spring_ai_productivity.repository;

import com.prathu.spring_ai_productivity.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task,Integer> {

}
