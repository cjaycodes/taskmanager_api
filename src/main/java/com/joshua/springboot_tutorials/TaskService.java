package com.joshua.springboot_tutorials;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class TaskService {


    private final List<Task> tasks = new ArrayList<>();
    private Long nextId = 1L;

    public List<Task> findAll() {
        return tasks;
    }

    public Task findById(Long id) {
        for (Task t : tasks) {
            if (t.getId().equals(id)) {
                return t;
            }
        }
        return null;
    }

    public synchronized Task create(Task task) {
        task.setId(nextId);    // 1. write the current number into the task's id box
        nextId++;              // 2. move the counter on for the next task
        tasks.add(task);       // 3. store the whole task (the one that was passed in)
        return task;           // 4. hand it back, now with its id
    }

    public void deleteById(Long id) {
        Task task = findById(id);   // 1. find the real task in the list (or null)
        tasks.remove(task);         // 2. remove it, AFTER the search, not inside a loop
    }
}





