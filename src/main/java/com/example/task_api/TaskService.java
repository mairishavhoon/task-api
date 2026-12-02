package com.example.task_api;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class TaskService {

    private final List<Task> taskList = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public TaskService() {
        taskList.add(new Task(idCounter.getAndIncrement(), "Learn Spring Boot fundamentals", true));
        taskList.add(new Task(idCounter.getAndIncrement(), "Understand HTTP GET and POST", false));
    }

    public List<Task> getAllTasks() {
        return taskList;
    }

    public Optional<Task> getTaskById(Long id) {
        for (Task t : taskList) {
            if (t.id().equals(id)) {
                return Optional.of(t);
            }
        }
        return Optional.empty();
    }

    public Task createTask(String title) {
        Task newTask = new Task(idCounter.getAndIncrement(), title, false);
        taskList.add(newTask);
        return newTask;
    }

    public boolean deleteTask(Long id) {
        return taskList.removeIf(t -> t.id().equals(id));
    }

    public Optional<Task> completeTask(Long id) {
        for (int i = 0; i < taskList.size(); i++) {
            Task t = taskList.get(i);
            if (t.id().equals(id)) {
                Task updated = new Task(t.id(), t.title(), true);
                taskList.set(i, updated);
                return Optional.of(updated);
            }
        }
        return Optional.empty();
    }
}