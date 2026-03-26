package com.blogapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blogapp.dto.CategoryDto;
import com.blogapp.model.Category;
import com.blogapp.repository.CategoryRepository;

@Service
public class CategoryService {

	@Autowired
	private CategoryRepository categoryRepo;

	public CategoryDto create(CategoryDto dto) {
		Category c = Category.builder().name(dto.getName()).build();
		Category saved = categoryRepo.save(c);
		dto.setId(saved.getId());
		return dto;
	}

	public CategoryDto update(Integer id, CategoryDto dto) {
		Category c = categoryRepo.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
		c.setName(dto.getName());
		categoryRepo.save(c);
		dto.setId(id);
		return dto;
	}

	public void delete(Integer id) {
		categoryRepo.deleteById(id);
	}

	public CategoryDto getById(Integer id) {
		Category c = categoryRepo.findById(id).orElseThrow(() -> new RuntimeException("Category not found"));
		return new CategoryDto(c.getId(), c.getName());
	}

	public List<CategoryDto> getAll() {
		return categoryRepo.findAll().stream().map(cat -> new CategoryDto(cat.getId(), cat.getName())).toList();
	}

}
