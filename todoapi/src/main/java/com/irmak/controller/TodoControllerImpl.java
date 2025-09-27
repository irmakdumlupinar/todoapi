package com.irmak.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.irmak.dto.TodoDto;
import com.irmak.entities.Todo;
import com.irmak.service.TodoServiceImpl;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@RestController
@RequestMapping(path = "/api/todo")
@Data
@AllArgsConstructor
@NoArgsConstructor

public class TodoControllerImpl implements ITodoController {
	@Autowired
	private TodoServiceImpl service;

	@GetMapping(path = "/list/all")
	public List<TodoDto> getAll() {
		return service.getAll();
	}

	@PostMapping(path = "/create")

	public TodoDto create(@Valid @RequestBody TodoDto todo) {
		return service.create(todo);
	}

	@GetMapping(path = "/get/{id}")
	public TodoDto getTodoById(@PathVariable(name = "id") Long id) {
		return service.getTodoById(id);
	}

	@DeleteMapping(path = "/delete/{id}")
	public void delete(@PathVariable(name = "id") Long id) {
		service.delete(id);
	}

	@Override
	@GetMapping(path = "update/{id}")
	public TodoDto update(@PathVariable(name = "id") Long id, @RequestBody TodoDto dto) {
		return service.update(id, dto);
	}

}
