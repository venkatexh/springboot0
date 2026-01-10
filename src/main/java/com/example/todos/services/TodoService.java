package com.example.todos.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.todos.data.TodoRepository;
import com.example.todos.entities.Todo;
import com.example.todos.requests.CreateTodoRequest;
import com.example.todos.responses.TodoResponse;

import java.util.Date;
import java.util.List;

@Service
public class TodoService {

  private TodoRepository todoRepository;

  @Autowired
  public List<TodoResponse> getAllTodos() {
    List<Todo> todoList;
    todoList = todoRepository.findAll();
    return todoList.stream().map(TodoResponse::new).toList();
  }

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
