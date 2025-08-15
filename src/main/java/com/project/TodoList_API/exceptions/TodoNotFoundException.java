package com.project.TodoList_API.exceptions;

public class TodoNotFoundException extends RuntimeException{

	private static final long serialVersionUID = 1L;
	
	public TodoNotFoundException(String msg) {
		super(msg);
	}

}
