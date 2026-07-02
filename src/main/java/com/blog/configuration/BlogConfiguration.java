package com.blog.configuration;

import java.io.IOException;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import com.blog.security.CustomUserDetailService;
import com.blog.security.JwtAuthenticationEntryPoint;
import com.blog.security.JwtAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
@EnableWebMvc
public class BlogConfiguration {
	
	public static final String[] PUBLIC_URLS= {
			"/api/v1/auth/**",
			"/v3/api-docs",
			"/swagger-resources/**",
			"/swagger-ui/index.html",
			"/swagger-ui/**",
			"/swagger-ui.html",
			"/webjars/**"
	};

	@Autowired
	CustomUserDetailService customUserDetailService;
	
	@Autowired
	JwtAuthenticationFilter authenticationFilter;
	@Autowired
	JwtAuthenticationEntryPoint authenticationEntryPoint;
	
	@Bean
	public ModelMapper mapper() {
		
		return new ModelMapper();
	}
	
	@Bean
	public SecurityFilterChain chain(HttpSecurity http) throws IOException{
		http.csrf(csrf->csrf.disable());
		http.authorizeHttpRequests(auth->auth
				.requestMatchers(PUBLIC_URLS).permitAll()
				.requestMatchers("/api/users/**").permitAll()
				.requestMatchers(HttpMethod.GET).permitAll()
				.anyRequest().authenticated())
		.exceptionHandling(exceptionhandling->exceptionhandling.authenticationEntryPoint(authenticationEntryPoint))
		.sessionManagement(session->session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
		.addFilterBefore(authenticationFilter,UsernamePasswordAuthenticationFilter.class)
		;
		return http.build();
	}
	
	@Bean
	public DaoAuthenticationProvider authenticationManager() {
		DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider(customUserDetailService);
		authenticationProvider.setPasswordEncoder(encoder());
		return authenticationProvider;
	}
	@Bean
	PasswordEncoder encoder() {
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authenticationManager1(
	        AuthenticationConfiguration configuration) throws Exception {

	    return configuration.getAuthenticationManager();
	}
}
