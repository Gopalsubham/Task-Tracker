package com.gopal.Task.Tracker.controller;

import com.gopal.Task.Tracker.model.Task;
import com.gopal.Task.Tracker.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TaskController {
    @Autowired
    private TaskService service;

    @GetMapping("task")
    public List<Task> getAllTask()
    {
        return service.getAllTask();
    }
    @GetMapping("task/{taskid}")
    public Task getTask(@PathVariable Long taskid)
    {
        return service.getTask(taskid);
    }

    @PostMapping("task")
    public Task createTask(@RequestBody Task task)
    {
       return service.createTask(task);
    }

    @PutMapping("task/{taskid}")
    public void updateTask(@PathVariable Long taskid,@RequestBody Task task)
    {
        service.updateTask(taskid,task);
    }
    @DeleteMapping("task/{taskid}")
    public String deletTask(@PathVariable Long taskid)
    {
        service.deletTask(taskid);
        return "deleted";
    }

}
