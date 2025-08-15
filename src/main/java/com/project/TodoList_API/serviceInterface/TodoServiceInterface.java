package com.project.TodoList_API.serviceInterface;

import java.util.List;

import com.project.TodoList_API.dto.Todo;
import com.project.TodoList_API.entity.TodoEntity;

public interface TodoServiceInterface {

	public String createTask(Todo task);
	
	public Todo getTaskById(int id);
	
	public List<Todo> getAllTasks();
	
	public Todo updateTaskById(int id, TodoEntity updatedEntity);
	
	public String deleteTaskById(int id);
	
	public Todo convertToTodo(TodoEntity entity);
	
	public List<Todo> getTodosByStatus(String status);
}
