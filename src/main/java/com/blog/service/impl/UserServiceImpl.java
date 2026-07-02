package com.blog.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.blog.configuration.AppConstants;
import com.blog.entities.Role;
import com.blog.entities.Users;
import com.blog.exceptions.ResourceNotFoundException;
import com.blog.payloads.UserDto;
import com.blog.repositories.RoleRepo;
import com.blog.repositories.UserRepository;
import com.blog.service.UserService;
@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
    private UserRepository repository;
	@Autowired
	private ModelMapper modelMapper;
	@Autowired
	private PasswordEncoder encoder;
	@Autowired
	RoleRepo roleRepo;

	@Override
	public UserDto createUser(UserDto userDto) {
		Users users = this.dtoToUser(userDto);
		Users savedUser = repository.save(users);
		
		return this.userToDto(savedUser);
	}

	@Override
	public UserDto updateUser(UserDto userDto, Integer userId) {
		
		Users users=	repository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User", "UserI Id", userId));
		users.setName(userDto.getName());
		users.setEmail(userDto.getEmail());
		users.setPassword(userDto.getPassword());
		users.setAbout(userDto.getAbout());
		
		Users updateUser = repository.save(users);
		
		return userToDto(updateUser);
	}

	@Override
	public void deleteUser(Integer userId) {
		Users users=	repository.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User", "UserI Id", userId));
		repository.delete(users);
	}

	@Override
	public List<UserDto> getAllUser() {
		List<Users> allUsers=	repository.findAll();	
		List<UserDto> allUserDto=	allUsers.stream().map(user ->userToDto(user)).collect(Collectors.toList());
		return allUserDto;
	}

	@Override
	public UserDto getUserById(Integer userId) {
		Users getUser = repository.findById(userId)
				.orElseThrow(()->new ResourceNotFoundException("User", "User Id", userId));	
		UserDto userDto= userToDto(getUser);
		return userDto;
	}
	
	public Users dtoToUser(UserDto dto) {
		Users users = modelMapper.map(dto, Users.class);
		return users;
	}
	
	public UserDto userToDto(Users users) {
		UserDto dto = modelMapper.map(users, UserDto.class);
		return dto;
	}

	@Override
	public UserDto registerNewUser(UserDto userDto) {
		Users user = dtoToUser(userDto);
		user.setPassword(encoder.encode(user.getPassword()));
		Role role = roleRepo.findById(AppConstants.NORMAL_USER).get();
		user.getRoles().add(role);
		Users savedUser = repository.save(user);
		
		return userToDto(savedUser);
	}
}
