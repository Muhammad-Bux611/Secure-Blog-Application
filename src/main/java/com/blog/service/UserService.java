package com.blog.service;

import java.util.List;

import com.blog.payloads.UserDto;

public interface UserService {
	
	UserDto registerNewUser(UserDto userDto);
	UserDto createUser(UserDto userDto);
	UserDto updateUser(UserDto userDto,Integer userId);
	void deleteUser(Integer userId);
	List<UserDto> getAllUser();
	UserDto getUserById(Integer userId);	
}
