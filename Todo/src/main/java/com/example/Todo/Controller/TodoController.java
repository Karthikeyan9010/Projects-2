package com.example.Todo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.Todo.Service.TodoService;
import com.example.Todo.entity.Todo;

@Controller
public class TodoController {
	
	@Autowired
	private TodoService service;
	
	@GetMapping("/")
	public String viewHomePage(Model model) {
		model.addAttribute("listTodos",service.getAllTodos());
		return "index";
	}
	
	@GetMapping("/new")
	public String showNewTodoForm(Model model) {
		model.addAttribute("todo",new Todo());
		return "addTodo";
	}
	
	@PostMapping("/save")
	public String saveTodo(@ModelAttribute Todo todo) {
		service.saveTodo(todo);
		return "redirect:/";
	}
	
	@PostMapping("/updateTodo")
	public String updateTodo(Todo todo) {
		service.saveTodo1(todo);
		return "redirect:/";
	}
	
	
	@GetMapping("/edit/{id}")
	public String showEditForm(@PathVariable int id, Model model) {
		
		model.addAttribute("todo",service.getTOdoById(id));
		return "editTodo";
		
	}
	
	@GetMapping("/delete/{id}")
	public String deleteTodo(@PathVariable int id) {
		service.deleteTodo(id);
		return "redirect:/";
	}

}
