package com.irmak.dto;


import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class TodoDto {
	
	private Long id;
	
    @NotBlank(message = "Title cannot be blank")
    private String title;
	private boolean completed = false;


}
