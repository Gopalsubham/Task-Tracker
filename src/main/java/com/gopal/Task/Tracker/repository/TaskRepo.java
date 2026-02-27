package com.gopal.Task.Tracker.repository;

import com.gopal.Task.Tracker.model.Task;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class TaskRepo {
    ArrayList<Task> tasks=new ArrayList<>();
//    private Long idCounter=1L;

    public TaskRepo()
    {
        tasks.add(new Task(1L,
                "Learn Spring Boot",
                "Complete REST API project",
                "PENDING",
                "HIGH"));
        tasks.add(new Task(2L,
                "Practice Coding",
                "Solve 5 DSA problems",
                "COMPLETED",
                "MEDIUM"));
        tasks.add(new Task(3L,
                "Workout",
                "30 minutes exercise",
                "PENDING",
                "LOW"));
    }

    public Task createTask(Task task) {
        tasks.add(task);
        return task;
    }

    public List<Task> getAllTask() {
        return tasks;
    }

    public Task getTask(Long taskid) {
        for(Task t:tasks)
        {
            if(t.getId()==taskid)
            {
                return t;
            }
        }
        return null;
    }


    public Task updateTask(Long taskid, Task task) {
        Task tasktoUpdate=null;
        for(Task t:tasks)
        {
            if(t.getId()== taskid)
            {
                tasktoUpdate=t;
            }
        }
        if(tasktoUpdate==null)
        {
            throw new RuntimeException("Task not found with id "+taskid);
        }
        tasktoUpdate.setTitle(task.getTitle());
        tasktoUpdate.setDescription(task.getDescription());
        tasktoUpdate.setStatus(task.getStatus());
        tasktoUpdate.setPriority(task.getPriority());

        return tasktoUpdate;

    }

    public void deletTask(Long taskid) {
        Task taskToDelete = null;
        for(Task t:tasks)
        {
            if(t.getId()==taskid)
            {
                taskToDelete=t;
            }
        }
        if(taskToDelete == null)
        {
            throw new RuntimeException("Task not found with id: "+taskid);
        }
        tasks.remove(taskToDelete);

    }
}
