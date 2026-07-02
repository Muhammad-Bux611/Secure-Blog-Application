package com.blog.controller;
import com.blog.service.UserService;
import com.blog.service.impl.CommentServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.exceptions.ApiException;
import com.blog.payloads.JwtAuthRequest;
import com.blog.payloads.UserDto;
import com.blog.security.JwtAuthResponse;
import com.blog.security.JwtTokenHelper;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

	@Autowired
	JwtTokenHelper helper;
	@Autowired
	UserDetailsService detailsService;
	
	@Autowired
	AuthenticationManager authenticationManager;
	
	@Autowired
	UserService service;
	
	@PostMapping("/login")
	public ResponseEntity<JwtAuthResponse> createJwt(@RequestBody JwtAuthRequest authRequest) throws Exception{
		
		authenticate(authRequest.getUsername(),authRequest.getPassword());

		UserDetails details = detailsService.loadUserByUsername(authRequest.getUsername());
		
		String token = helper.generateToken(details);
		
		return new ResponseEntity<JwtAuthResponse>(new JwtAuthResponse(token),HttpStatus.OK);
		
	}


	private void authenticate(String username, String password) throws Exception  {
		UsernamePasswordAuthenticationToken authenticationToken =
				new UsernamePasswordAuthenticationToken(username,password);
		try {
		authenticationManager.authenticate(authenticationToken);
		}catch (BadCredentialsException e) {
			
			throw new ApiException("Invalid username or password");
		}
	}
	
	
	@PostMapping("/register")
	public ResponseEntity<UserDto> registerUser(@RequestBody UserDto userDto) {
	UserDto user = service.registerNewUser(userDto);
	return new ResponseEntity<UserDto>(user,HttpStatus.CREATED);
	}
	
}
