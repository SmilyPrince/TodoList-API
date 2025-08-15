package com.project.TodoList_API.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project.TodoList_API.dto.Todo;
import com.project.TodoList_API.entity.TodoEntity;
import com.project.TodoList_API.service.TodoService;

@RestController
@RequestMapping("/api")
public class TodoController {

	@Autowired
	private TodoService service;

	@GetMapping("/todos")
	public ResponseEntity<List<Todo>> getAllTodos() {
		List<Todo> todos = service.getAllTasks();
		return new ResponseEntity<>(todos, HttpStatus.OK);
	}

	@GetMapping("/todos/{id}")
	public ResponseEntity<Todo> getTodoById(@PathVariable int id) {
			Todo todo = service.getTaskById(id);
			if(todo != null) return ResponseEntity.ok(todo);
			return ResponseEntity.notFound().build();
	}

	@PostMapping("/todos")
	public ResponseEntity<String> createTodo(@RequestBody Todo task) {
		String result = service.createTask(task);
		return ResponseEntity.status(HttpStatus.CREATED).body(result);
	}

	@PutMapping("/todos/{id}")
	public ResponseEntity<String> updateTodo(@PathVariable int id, @RequestBody TodoEntity todoEntity) {
		Todo updatedTodo = service.updateTaskById(id, todoEntity);
		if(updatedTodo != null) {
			return ResponseEntity.ok("Todo updated successfully: " + updatedTodo);
		}
		return ResponseEntity.notFound().build();
	}

	@DeleteMapping("/todos/{id}")
    public ResponseEntity<String> deleteTodo(@PathVariable int id) {
        String result = service.deleteTaskById(id);
        // Correct typo and use proper success check
        if (result.contains("Task deleted successfully..!")) {
            return ResponseEntity.ok(result);
        }
        return ResponseEntity.notFound().build();
    }
}
