package com.example.todos.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.todos.entities.Todo;
import com.example.todos.requests.CreateTodoRequest;

import java.util.Date;

@Service
public class TodoService {

  @Autowired
  public Todo createTodo(CreateTodoRequest newTodoRequest) {
    Todo todo = new Todo();
    todo.setId(newTodoRequest.getId());
    todo.setTitle(newTodoRequest.getTitle());
    todo.setDescription(newTodoRequest.getDescription());
    todo.setCompleted(newTodoRequest.getCompleted());
    todo.setCreatedAt(new Date());
    return todo;
  }
}
