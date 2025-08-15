package com.project.TodoList_API.dto;

import java.sql.Timestamp;
import java.time.LocalDate;

public class Todo {

	private int id;
	private String title;
	private String description;
	private String status;
	private LocalDate dueDate;
	private Timestamp createdAt;

	public Todo(int id, String title, String description, String status, LocalDate dueDate, Timestamp createdAt) {
		this.id = id;
		this.title = title;
		this.description = description;
		this.status = status;
		this.dueDate = dueDate;
		this.createdAt = createdAt;
	}

	public Todo() {

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public LocalDate getDueDate() {
		return dueDate;
	}

	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}

	public Timestamp getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Timestamp createdAt) {
		this.createdAt = createdAt;
	}

	@Override
	public String toString() {
		return "Todo [id=" + id + ", title=" + title + ", description=" + description + ", status=" + status
				+ ", dueDate=" + dueDate + ", createdAt=" + createdAt + "]";
	}

}
