package org.example.todo.Controller;

import org.example.todo.Api.TaskTrackerApiResponse;
import org.example.todo.Model.TaskTracker;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping(path = "/api/v1/tasktracker")
public class TaskTrackerController
{

    ArrayList<TaskTracker> taskTrackers = new ArrayList<>();

    @PostMapping("/add")
    public TaskTrackerApiResponse addTask(@RequestBody TaskTracker task){
        taskTrackers.add(task);
        return new TaskTrackerApiResponse("task added successfuly");
    }

    @GetMapping("/get")
    public ArrayList<TaskTracker> getTasks(){
        return taskTrackers;
    }

    @PutMapping("/update/{index}")
    public TaskTrackerApiResponse updateTask(@PathVariable int index, @RequestBody TaskTracker task){
        taskTrackers.set(index, task);
        return new TaskTrackerApiResponse("task updated successfuly");
    }

    @DeleteMapping("/remove/{index}")
    public TaskTrackerApiResponse removeTask(@PathVariable int index){
        taskTrackers.remove(index);
        return new TaskTrackerApiResponse("task removed successfuly");
    }

    @PutMapping("/done/{index}")
    public TaskTrackerApiResponse doneTask(@PathVariable int index){
        taskTrackers.get(index).setStatus(true);
        return new TaskTrackerApiResponse("task marked as done");
    }

    @GetMapping("/get/{title}")
    public TaskTracker getTaskByTitle(@PathVariable String title){
        for (TaskTracker task : taskTrackers)
        {
            if (task.getTitle().equals(title)){
                return task;
            }
        }
        return null;
    }

}
