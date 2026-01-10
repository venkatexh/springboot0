package com.example.todos.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.todos.entities.Todo;
import com.example.todos.requests.CreateTodoRequest;
import com.example.todos.services.TodoService;
import com.example.todos.responses.TodoResponse;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {
  private TodoService todoService;

  public TodoController(TodoService todoService) {
    this.todoService = todoService;
  }

  @GetMapping("path")
  public List<TodoResponse> getAllTodos() {
      return todoService.getAllTodos();
  }
  
  @PostMapping("path")
  public Todo createTodo(@RequestBody CreateTodoRequest newTodoRequest) {
      return todoService.createTodo(newTodoRequest);
  }
  
}
