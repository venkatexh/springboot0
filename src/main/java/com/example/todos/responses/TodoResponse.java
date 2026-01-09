package com.example.todos.responses;

import com.example.todos.entities.Todo;
import lombok.Data;

@Data
public class TodoResponse {
  private Long id;
  private String title;
  private String description;
  private Boolean completed;
  
  public TodoResponse(Todo todo){
    this.id = todo.getId();
    this.title = todo.getTitle();
    this.description = todo.getDescription();
    this.completed = todo.getCompleted();
  }
}
