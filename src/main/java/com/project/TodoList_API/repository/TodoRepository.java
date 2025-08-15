package com.project.TodoList_API.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.project.TodoList_API.entity.TodoEntity;

public interface TodoRepository extends JpaRepository<TodoEntity, Integer> {

	public Optional<TodoEntity> findTaskById(int id);

	public List<TodoEntity> findByStatus(String status);
	
	public List<TodoEntity> findByDueDateBefore(LocalDate date);

}
