package com.prathu.spring_ai_productivity.service;

import com.prathu.spring_ai_productivity.model.Task;
import com.prathu.spring_ai_productivity.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    @Autowired
    TaskRepository taskRepository;
    public Task createTask(Task task){
        return taskRepository.save(task);
    }
    public List<Task> getAllTasks(){
        return taskRepository.findAll();
    }
    public Task getTaskById(int id){

        Optional<Task> task=taskRepository.findById(id);
        return task.orElse(null);
    }
}
