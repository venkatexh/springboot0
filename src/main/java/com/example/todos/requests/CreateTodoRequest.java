package com.example.todos.requests;
import org.springframework.stereotype.Component;

import lombok.Data;

@Component
@Data
public class CreateTodoRequest {
  
  private Long id;
  private String title;
  private String description;
  private Boolean completed;
}
