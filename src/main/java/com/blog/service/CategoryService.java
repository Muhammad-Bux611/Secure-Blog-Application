package com.blog.service;

import java.util.List;

import com.blog.payloads.CategoryDto;

public interface CategoryService {

	CategoryDto createCategory(CategoryDto categoryDto);
	CategoryDto updateCategory(CategoryDto categoryDto, int categoryId);
	CategoryDto getCategoryById(int categoryId);
	void deleteCategory(int categoryId);
	List<CategoryDto> getAllCategory();
	
}
