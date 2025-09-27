package com.irmak.service;

import java.util.List;

import com.irmak.dto.TodoDto;
import com.irmak.entities.Todo;

public interface ITodoService {

	public List<TodoDto> getAll();
    public TodoDto create(TodoDto todo);
    public void delete(Long id);
    public TodoDto getTodoById(Long id);
	 public TodoDto update(Long id,TodoDto dto);

}
