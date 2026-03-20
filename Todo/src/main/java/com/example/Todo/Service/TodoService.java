package com.example.Todo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Todo.Repository.TodoRepository;
import com.example.Todo.entity.Todo;

@Service
public class TodoService {
	
	@Autowired
	private TodoRepository repo;
	
	public List<Todo> getAllTodos(){
		return repo.findAll();
	}
	
	public void saveTodo(Todo todo) {
		repo.save(todo);
	}

	public Todo getTOdoById(int id) {
		return repo.findById(id).orElse(null);
	}
	
	public void deleteTodo(int id) {
		repo.deleteById(id);
	}
	
	public void saveTodo1(Todo todo) {
		repo.save(todo);
	}
}
