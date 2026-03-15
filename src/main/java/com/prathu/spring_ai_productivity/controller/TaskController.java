package com.prathu.spring_ai_productivity.controller;

import com.prathu.spring_ai_productivity.model.Task;
import com.prathu.spring_ai_productivity.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TaskController {
    @Autowired
    private TaskService service;
     @PostMapping("/task")
    public Task createTask(Task task){
        return service.createTask(task);
    }
@GetMapping("/tasks")
    public List<Task> getAllTasks(){
        return service.getAllTasks();
    }
@GetMapping("/tasks/{id}")
    public Task getTasksById(@PathVariable int id){
        return service.getTasksById(id);
    }
}
