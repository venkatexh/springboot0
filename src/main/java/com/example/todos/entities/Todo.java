package com.example.todos.entities;
import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@Table(name = "todos")
public class Todo {
  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;
  private Long userId;

  @Lob
  @Column(columnDefinition = "title")
  private String title;
  private String description;
  private Boolean completed;

  private Date createdAt;
}
