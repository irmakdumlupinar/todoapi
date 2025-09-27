package com.irmak.controller;

import java.util.List;

import com.irmak.dto.TodoDto;
import com.irmak.entities.Todo;

public interface ITodoController {
	public List<TodoDto> getAll();
	public TodoDto create(TodoDto todo);
	public TodoDto getTodoById( Long id);
	 public void delete(Long id);
	 public TodoDto update(Long id,TodoDto dto);
	
}
