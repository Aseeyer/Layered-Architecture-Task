package com.todo.app.service;

import com.todo.app.dto.TodoRequest;
import com.todo.app.dto.TodoResponse;
import com.todo.app.model.Priority;

import java.util.List;

public interface TodoService {

    TodoResponse createTodo(TodoRequest request);

    List<TodoResponse> getAllTodos();

    TodoResponse getTodoById(Long id);

    TodoResponse updateTodo(Long id, TodoRequest request);

    void deleteTodo(Long id);

    TodoResponse toggleTodoStatus(Long id);

    List<TodoResponse> getTodosByStatus(boolean completed);

    List<TodoResponse> getTodosByPriority(Priority priority);
}
