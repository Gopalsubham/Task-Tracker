package com.gopal.Task.Tracker.service;

import com.gopal.Task.Tracker.model.Task;
import com.gopal.Task.Tracker.repository.TaskRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TaskService {
    private TaskRepo repo;

    public TaskRepo getRepo() {
        return repo;
    }
    @Autowired
    public void setRepo(TaskRepo repo) {
        this.repo = repo;
    }

    public Task createTask(Task task)
    {
        repo.createTask(task);
        return task;
    }

    public List<Task> getAllTask()
    {
        return repo.getAllTask();
    }

    public Task getTask(Long taskid) {
        return repo.getTask(taskid);
    }


    public void updateTask(Long taskid, Task task) {
        repo.updateTask(taskid,task);
    }

    public void deletTask(Long taskid) {
        repo.deletTask(taskid);

    }
}
