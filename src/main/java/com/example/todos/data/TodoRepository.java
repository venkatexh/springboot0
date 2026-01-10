package com.example.todos.data;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.todos.entities.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {
  // List<Todo> findByUserId(Long userId);

  // @Query(value="SELECT id from todo WHERE user_id = : userId ORDER BY created_at DESC LIMIT 5", nativeQuery=true)
  // List<Todo> findTopByuserId(@Param("userId") Long userId);

  List<Todo> findAll();

  @Query(value="SELECT * from todo LIMIT 10", nativeQuery = true)
  List<Todo> findTop10Todos();
  
}
