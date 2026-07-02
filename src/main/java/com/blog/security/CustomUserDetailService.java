package com.blog.security;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import com.blog.entities.Users;
import com.blog.exceptions.ResourceNotFoundException;
import com.blog.repositories.UserRepository;

@Component
public class CustomUserDetailService implements UserDetailsService {

	@Autowired
	UserRepository userRepository;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Users users = userRepository.findByEmail(username).orElseThrow(
				()->new ResourceNotFoundException("User",username,0)
				);
		List<SimpleGrantedAuthority> authorties = users.getRoles().stream().map(role->new SimpleGrantedAuthority(role.getRoleName())).collect(Collectors.toList());
		return User.builder().username(users.getEmail()).password(users.getPassword()).authorities(authorties).build();
	}
	
	
}
