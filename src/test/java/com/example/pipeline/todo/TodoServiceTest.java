package com.example.pipeline.todo;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class TodoServiceTest {

    // JUnit creates a new test-class instance per test, so every test gets a fresh, empty service.
    private final TodoService service = new TodoService(new TodoValidator());

    @Test
    void createReturnsNotDoneTodoWithId() {
        Todo todo = service.create("Buy milk");

        assertThat(todo.id()).isPositive();
        assertThat(todo.title()).isEqualTo("Buy milk");
        assertThat(todo.done()).isFalse();
    }

    @Test
    void createAssignsDifferentIds() {
        Todo first = service.create("First");
        Todo second = service.create("Second");

        assertThat(second.id()).isGreaterThan(first.id());
    }

    @Test
    void createRejectsBlankTitle() {
        assertThatThrownBy(() -> service.create("  "))
                .isInstanceOf(InvalidTodoException.class);
    }

    @Test
    void listReturnsTodosInCreationOrder() {
        service.create("First");
        service.create("Second");

        assertThat(service.list()).extracting(Todo::title).containsExactly("First", "Second");
    }

    @Test
    void markDoneSetsTheDoneFlag() {
        Todo created = service.create("Buy milk");

        Todo updated = service.markDone(created.id());

        assertThat(updated.done()).isTrue();
        assertThat(service.list()).extracting(Todo::done).containsExactly(true);
    }

    @Test
    void markDoneOnUnknownIdThrowsNotFound() {
        assertThatThrownBy(() -> service.markDone(999))
                .isInstanceOf(TodoNotFoundException.class)
                .hasMessageContaining("999");
    }
}
