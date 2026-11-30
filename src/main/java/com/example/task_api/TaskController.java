package com.example.task_api;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    //temporary in memory database
    private final List<Task> taskList = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    //Constructor
    public TaskController() {
        taskList.add(new Task(idCounter.getAndIncrement(), "Learn Spring Boot fundamentals", true));
        taskList.add(new Task(idCounter.getAndIncrement(), "Understand HTTP GET and POST", false));
    }

    @GetMapping
    public List<Task> getAllTasks() {
        return taskList;
    }

    @PostMapping
    public Task createTask(@RequestBody Task incoming) {
        Task newTask = new Task(idCounter.getAndIncrement(), incoming.title(), false);
        taskList.add(newTask);
        return newTask;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        for (Task t : taskList) {
            if (t.id().equals(id)) {
                return ResponseEntity.ok(t);
            }
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeTaskById(@PathVariable Long id) {
        boolean removed = taskList.removeIf(t -> t.id().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @PatchMapping("/{id}/complete")
    public ResponseEntity<Task> updateTaskById(@PathVariable Long id) {
        for (int i = 0; i < taskList.size(); i++) {
            Task t = taskList.get(i);
            if (t.id().equals(id)) {
                Task updated = new Task(t.id(), t.title(), true);
                taskList.set(i, updated);
                return ResponseEntity.ok(updated);
            }
        }
        return ResponseEntity.notFound().build();
    }
}