package com.example.pipeline.todo;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

// Slice test: only the web layer is started. The service is a fake (mock), so we test
// URLs, status codes and JSON shapes, not the business logic.
@WebMvcTest(TodoController.class)
class TodoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TodoService service;

    @Test
    void postWithValidTitleReturns201AndTheTodo() throws Exception {
        when(service.create("Buy milk")).thenReturn(new Todo(1, "Buy milk", false));

        mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"Buy milk\"}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.title").value("Buy milk"))
                .andExpect(jsonPath("$.done").value(false));
    }

    @Test
    void postWithInvalidTitleReturns400AndErrorMessage() throws Exception {
        when(service.create("  ")).thenThrow(new InvalidTodoException("title must not be blank"));

        mockMvc.perform(post("/todos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"title\":\"  \"}"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.error").value("title must not be blank"));
    }

    @Test
    void getReturnsAllTodos() throws Exception {
        when(service.list()).thenReturn(List.of(
                new Todo(1, "First", false),
                new Todo(2, "Second", true)));

        mockMvc.perform(get("/todos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[1].title").value("Second"))
                .andExpect(jsonPath("$[1].done").value(true));
    }

    @Test
    void putDoneReturnsTheUpdatedTodo() throws Exception {
        when(service.markDone(1)).thenReturn(new Todo(1, "Buy milk", true));

        mockMvc.perform(put("/todos/1/done"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.done").value(true));
    }

    @Test
    void putDoneForUnknownIdReturns404() throws Exception {
        when(service.markDone(42)).thenThrow(new TodoNotFoundException(42));

        mockMvc.perform(put("/todos/42/done"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("todo 42 not found"));
    }
}
