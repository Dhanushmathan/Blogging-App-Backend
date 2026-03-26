package com.blogapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blogapp.dto.CategoryDto;
import com.blogapp.service.CategoryService;

@RestController
@RequestMapping("/api/category")
public class CategoryController {

	@Autowired
	private CategoryService categoryService;

	@PostMapping("/")
	public CategoryDto create(@RequestBody CategoryDto dto) {
		return categoryService.create(dto);
	}

	@PutMapping("/{id}")
	public CategoryDto update(@PathVariable Integer id, @RequestBody CategoryDto dto) {
		return categoryService.update(id, dto);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Integer id) {
		categoryService.delete(id);
	}

	@GetMapping("/{id}")
	public CategoryDto getOne(@PathVariable Integer id) {
		return categoryService.getById(id);
	}

	@GetMapping("/")
	public List<CategoryDto> getAll() {
		return categoryService.getAll();
	}
}
