package com.prathu.spring_ai_productivity.controller;

import com.prathu.spring_ai_productivity.model.Task;
import com.prathu.spring_ai_productivity.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TaskController {
    @Autowired
    private TaskService service;
     @PostMapping("/task")
    public Task createTask(@RequestBody Task task){
        return service.createTask(task);
    }
@GetMapping("/tasks")
    public List<Task> getAllTasks(){

         return service.getAllTasks();
    }
@GetMapping("/tasks/{id}")
    public Task getTaskById(@PathVariable int id){
        return service.getTaskById(id);
    }
}
