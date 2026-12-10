package com.example.pipeline.todo;

public record Todo(long id, String title, boolean done) {

    public Todo markDone() {
        return new Todo(id, title, true);
    }
}
