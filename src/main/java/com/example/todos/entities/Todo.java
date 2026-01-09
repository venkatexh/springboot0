package com.example.todos.entities;
import lombok.Data;

import java.util.Date;

@Data
public class Todo {
  private Long id;
  private String title;
  private String description;
  private Boolean completed;
  private Date createdAt;
}
