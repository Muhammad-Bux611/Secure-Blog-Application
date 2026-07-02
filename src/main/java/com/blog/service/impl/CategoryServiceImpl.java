package com.blog.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blog.entities.Category;
import com.blog.exceptions.ResourceNotFoundException;
import com.blog.payloads.CategoryDto;
import com.blog.repositories.CategoryRepo;
import com.blog.service.CategoryService;
@Service
public class CategoryServiceImpl  implements CategoryService{
	
	@Autowired
	CategoryRepo categoryRepo;
	@Autowired
	ModelMapper mapper;

	@Override
	public CategoryDto createCategory(CategoryDto categoryDto) {
		// TODO Auto-generated method stub
		
		Category category = mapper.map(categoryDto, Category.class);
		Category savedCategory  = categoryRepo.save(category);
		return categoryToDTO(savedCategory);
	}

	@Override
	public CategoryDto updateCategory(CategoryDto categoryDto, int categoryId) {
		// TODO Auto-generated method stub
		
		Category category = categoryRepo.findById(categoryId).orElseThrow(()->
			new ResourceNotFoundException("Category", "CategoryId", categoryId)
		);
		
		category.setCategoryTitle(categoryDto.getCategoryTitle());
		category.setCategoryDiscription(categoryDto.getCategoryDiscription());
		
		Category updateCategory = categoryRepo.save(category);
		
		
		
		return categoryToDTO(updateCategory);
	}

	@Override
	public CategoryDto getCategoryById(int categoryId) {
		// TODO Auto-generated method stub
		
		Category category = categoryRepo.findById(categoryId).orElseThrow(()->
		new ResourceNotFoundException("Category", "CategoryId", categoryId)
	);
		
		return categoryToDTO(category);
	}

	@Override
	public void deleteCategory(int categoryId) {
		// TODO Auto-generated method stub
		
		Category category = categoryRepo.findById(categoryId).orElseThrow(()->
		new ResourceNotFoundException("Category", "CategoryId", categoryId)
	);
		
		categoryRepo.delete(category);
		
	}

	@Override
	public List<CategoryDto> getAllCategory() {
		// TODO Auto-generated method stub
		
		List<Category> allCategories = categoryRepo.findAll();
		
	List<CategoryDto> allList =	allCategories.stream().map(cat->categoryToDTO(cat)).collect(Collectors.toList());
		
		return allList;
	}

	
	public CategoryDto categoryToDTO(Category category) {
		return mapper.map(category, CategoryDto.class);
	}
	
	public Category dtoToCategory(CategoryDto categoryDto) {
		return mapper.map(categoryDto, Category.class);
	}
	
}
