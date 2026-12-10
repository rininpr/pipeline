package com.example.pipeline.todo;

import org.springframework.stereotype.Component;

@Component
public class TodoValidator {

    public static final int MAX_TITLE_LENGTH = 100;

    /** Returns the cleaned (trimmed) title, or throws if the title breaks a rule. */
    public String validateTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new InvalidTodoException("title must not be blank");
        }
        String trimmed = title.trim();
        if (trimmed.length() > MAX_TITLE_LENGTH) {
            throw new InvalidTodoException(
                    "title must be at most " + MAX_TITLE_LENGTH + " characters");
        }
        return trimmed;
    }
}
