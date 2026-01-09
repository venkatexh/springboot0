package com.example.todos.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.todos.entities.Todo;
import com.example.todos.requests.CreateTodoRequest;
import com.example.todos.services.TodoService;


@RestController
@RequestMapping("/todos")
public class TodosController {
  private TodoService todoService;

  @PostMapping("path")
  public Todo createTodo(@RequestBody CreateTodoRequest newTodoRequest) {
      return todoService.createTodo(newTodoRequest);
  }
  
}
