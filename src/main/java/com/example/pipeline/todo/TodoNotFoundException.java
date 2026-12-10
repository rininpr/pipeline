package com.example.pipeline.todo;

public class TodoNotFoundException extends RuntimeException {
    public TodoNotFoundException(long id) {
        super("todo " + id + " not found");
    }
}
