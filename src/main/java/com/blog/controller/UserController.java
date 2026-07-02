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
import com.blog.payloads.UserDto;
import com.blog.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	private UserService service;
	
	@PostMapping("/")
	public ResponseEntity<UserDto> createUserDto(@Valid  @RequestBody UserDto dto){
		
	UserDto savedDto=	service.createUser(dto);
	return ResponseEntity.status(HttpStatus.CREATED).body(savedDto);
	}
	
	@GetMapping("/")
	public ResponseEntity<List<UserDto>> getAllUsers(){
	
		List<UserDto> allUsers = service.getAllUser();
		return ResponseEntity.status(HttpStatus.OK).body(allUsers);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<UserDto> getById(@PathVariable("id") int id) {
		UserDto userbyId = service.getUserById(id);
		return ResponseEntity.status(HttpStatus.FOUND).body(userbyId);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ApiResponse> deleteUser(@PathVariable("id") int id){
		service.deleteUser(id);
		return new ResponseEntity<ApiResponse>(new ApiResponse("User deleted successfully", true),HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<UserDto> updateUserDto(@Valid @RequestBody UserDto userDto, @PathVariable("id") int id){
		UserDto updatedUser = service.updateUser(userDto, id);
		return ResponseEntity.ok(updatedUser);
	}
}
