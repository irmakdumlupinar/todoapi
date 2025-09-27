package com.irmak.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.irmak.dto.TodoDto;
import com.irmak.entities.Todo;
import com.irmak.exception.ResourceNotFoundException;
import com.irmak.repository.TodoRepository;

@Service
public class TodoServiceImpl implements ITodoService {

	@Autowired
	private TodoRepository repo;

	public List<TodoDto> getAll() {
		// 1) Önce entity listesini çek
		List<Todo> todos = repo.findAll();

		// 2) DTO listesi oluştur
		List<TodoDto> dtoList = new ArrayList<>();

		// 3) Her bir entity için forEach ile dönüştür
		for (Todo todo : todos) {
			TodoDto dto = new TodoDto();
			BeanUtils.copyProperties(todo, dto);
			dtoList.add(dto);
		}

		// 4) DTO listesi dön
		return dtoList;
	}

	@Override
	public TodoDto create(TodoDto todo) {
		if (todo.getTitle() == null || todo.getTitle().trim().isEmpty()) {
			throw new IllegalArgumentException("Title cannot be empty");
		}

		Todo entity = new Todo();
		BeanUtils.copyProperties(todo, entity);

		Todo saved = repo.save(entity);

		TodoDto result = new TodoDto();
		BeanUtils.copyProperties(saved, result);
		return result;
	}

	@Override
	public void delete(Long id) {
		Optional<Todo> optionalTodo = repo.findById(id);

		if (optionalTodo.isEmpty()) {
			throw new ResourceNotFoundException("Todo with id " + id + " not found");

		}

		Todo todo = optionalTodo.get();

		// Silmeden önce DTO'ya kopyala
		TodoDto dto = new TodoDto();
		BeanUtils.copyProperties(todo, dto);

		// Silme işlemi
		repo.deleteById(id);

	}

	@Override
	public TodoDto getTodoById(Long id) {
		Optional<Todo> optionalTodo = repo.findById(id);
		if (optionalTodo.isEmpty())
			throw new ResourceNotFoundException("Todo with id " + id + " not found");

		TodoDto dto = new TodoDto();
		BeanUtils.copyProperties(optionalTodo.get(), dto);
		return dto;
	}

	@Override
	public TodoDto update(Long id, TodoDto dto) {
		
		 if (dto.getId() != null && !dto.getId().equals(id)) {
		        throw new IllegalArgumentException("ID değiştirilemez, path'teki id ile eşleşmiyor!");
		    }
		
		// 1) Kaydı bul
		Todo existing = repo.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Todo with id " + id + " not found"));

		// 2) Alanları güncelle
		existing.setTitle(dto.getTitle());
		existing.setCompleted(dto.isCompleted());

		// 3) Kaydet
		Todo updated = repo.save(existing);

		// 4) DTO oluştur ve geri döndür
		TodoDto result = new TodoDto();
		BeanUtils.copyProperties(updated, result);
		return result;
	}

}
