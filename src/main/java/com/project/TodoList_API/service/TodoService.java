package com.project.TodoList_API.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.TodoList_API.dto.Todo;
import com.project.TodoList_API.entity.TodoEntity;
import com.project.TodoList_API.exceptions.TodoNotFoundException;
import com.project.TodoList_API.repository.TodoRepository;
import com.project.TodoList_API.serviceInterface.TodoServiceInterface;

@Service
public class TodoService implements TodoServiceInterface {

	@Autowired
	private TodoRepository repository;

	@Override
	public String createTask(Todo task) {
		TodoEntity todoEntity = new TodoEntity(task.getId(), task.getTitle(), task.getDescription(), task.getStatus(),
				task.getDueDate(), task.getCreatedAt());
		repository.save(todoEntity);
		return "Task created successfully";
	}

	@Override
	public Todo getTaskById(int id) {
		Optional<TodoEntity> todoEntityoptional = repository.findTaskById(id);
		if(todoEntityoptional.isPresent()) {
			return todoEntityoptional.map(this::convertToTodo).orElse(null);
		}
		throw new TodoNotFoundException("Todo Not found in this ID " + id);
	}

	@Override
	public List<Todo> getAllTasks() {
		List<TodoEntity> todoEntities = repository.findAll();
		return todoEntities.stream().map(this::convertToTodo).collect(Collectors.toList());
	}

	@Override
	public Todo updateTaskById(int id, TodoEntity updatedEntity) {
		Optional<TodoEntity> existingEntityOptional = repository.findTaskById(id);
		if (existingEntityOptional.isPresent()) {
			TodoEntity existingEntity = existingEntityOptional.get();
			existingEntity.setTitle(updatedEntity.getTitle());
			existingEntity.setDescription(updatedEntity.getDescription());
			existingEntity.setStatus(updatedEntity.getStatus());
			existingEntity.setDueDate(updatedEntity.getDueDate());
			existingEntity.setCreatedAt(updatedEntity.getCreatedAt());
			
			// save the updated entity in database 
			TodoEntity savedEntity = repository.save(existingEntity);
			return convertToTodo(savedEntity);
		} else {
			throw new TodoNotFoundException("Todo not found in this ID " + id);
		}
	}

	@Override
	public Todo convertToTodo(TodoEntity todoEntity) {
		return new Todo(todoEntity.getId(), todoEntity.getTitle(), todoEntity.getDescription(), todoEntity.getStatus(),
				todoEntity.getDueDate(), todoEntity.getCreatedAt());
	}

	@Override
	public String deleteTaskById(int id) {
		Optional<TodoEntity> checking = repository.findTaskById(id);
		if (checking.isPresent()) {
			repository.deleteById(id);
			return "Task deleted successfully..!";
		} else {
			throw new TodoNotFoundException("Task not found in this ID " + id);
		}
	}

	@Override
    public List<Todo> getTodosByStatus(String status) {
        List<TodoEntity> todoEntities = repository.findByStatus(status);
        return 
        		todoEntities.stream().map(this::convertToTodo).collect(Collectors.toList());
    }
}