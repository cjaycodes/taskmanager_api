package com.joshua.springboot_tutorials;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Transactional(readOnly = true)
    public List<Task> findAll() {
        return taskRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Task findById(Long id) {
        return taskRepository.findById(id).orElse(null);
    }

    @Transactional(readOnly = true)
    public List<Task> findOpenTasks() {
        return taskRepository.findByDoneFalse();
    }

    @Transactional
    public Task create(Task task) {
        return taskRepository.save(task);
    }

    @Transactional
    public Task update(Long id, Task updates) {
        Task existing = taskRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        if (updates.getTitle() != null && !updates.getTitle().isBlank()) {
            existing.setTitle(updates.getTitle());
        }
        existing.setDone(updates.getDone());
        return taskRepository.save(existing);
    }

    @Transactional
    public Task markDone(Long id, boolean done) {
        Task existing = taskRepository.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setDone(done);
        return taskRepository.save(existing);
    }

    @Transactional
    public void deleteById(Long id) {
        taskRepository.deleteById(id);
    }

    @Transactional
    public void deleteAll() {
        taskRepository.deleteAll();
    }
}