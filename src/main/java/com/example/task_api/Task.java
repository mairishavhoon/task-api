package com.example.task_api;

public record Task(Long id, String title, Boolean completed) {
    // Convenient constructor for incoming POST requests:
    public Task(String title) {
        this(null, title, false);
    }
}
