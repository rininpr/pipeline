package com.example.pipeline.todo;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import org.springframework.stereotype.Service;

@Service
public class TodoService {

    private final TodoValidator validator;
    private final Map<Long, Todo> store = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public TodoService(TodoValidator validator) {
        this.validator = validator;
    }

    public Todo create(String title) {
        String cleanTitle = validator.validateTitle(title);
        Todo todo = new Todo(nextId.getAndIncrement(), cleanTitle, false);
        store.put(todo.id(), todo);
        return todo;
    }

    public List<Todo> list() {
        return store.values().stream()
                .sorted(Comparator.comparingLong(Todo::id))
                .toList();
    }

    public Todo markDone(long id) {
        Todo existing = store.get(id);
        if (existing == null) {
            throw new TodoNotFoundException(id);
        }
        Todo done = existing.markDone();
        store.put(id, done);
        return done;
    }
}
