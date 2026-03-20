package com.example.Todo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Todo.entity.Todo;

public interface TodoRepository extends JpaRepository<Todo, Integer> {

}
