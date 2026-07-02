package com.blog.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.payloads.ApiResponse;
import com.blog.payloads.CategoryDto;
import com.blog.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

	@Autowired
	CategoryService categoryService;
	
	@PostMapping("/")
	public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CategoryDto categoryDto){
		
		CategoryDto dto = categoryService.createCategory(categoryDto);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(dto);
	}
	
	@PutMapping("/{catId}")
	public ResponseEntity<CategoryDto> updateCategory(@Valid
			@RequestBody CategoryDto categoryDto, @PathVariable int catId){
		
		CategoryDto updated = categoryService.updateCategory(categoryDto,catId);
		
		return ResponseEntity.status(HttpStatus.OK).body(updated);
	}
	
	@GetMapping("/{catId}")
	public ResponseEntity<CategoryDto> getCategory( @PathVariable int catId){
		
		CategoryDto categoryDto = categoryService.getCategoryById(catId);
		
		return ResponseEntity.status(HttpStatus.OK).body(categoryDto);
	}
	
	
	@GetMapping("/")
	public ResponseEntity<List<CategoryDto>> getCategories(){
		
		List<CategoryDto> dtos = categoryService.getAllCategory();
		return ResponseEntity.status(HttpStatus.OK).body(dtos);
	}
	
	
	@DeleteMapping("/{catId}")
	public ResponseEntity<ApiResponse> deleteCategory( @PathVariable int catId){
		categoryService.deleteCategory(catId);
		return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Category deleted successfully", true));
	}
	
	
	
	
}
