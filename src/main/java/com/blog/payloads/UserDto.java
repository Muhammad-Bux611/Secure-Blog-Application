package com.blog.payloads;

import org.hibernate.validator.constraints.Length;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Getter
@Setter
public class UserDto {

	private int id;
	@NotEmpty
	@Size(min = 3 , max = 15 ,message = "name should between 3 -15 chars not more then 15 nor less than 3")
	private String name;
	@Email(message = "email should be correct ")
	private String email;
	@NotEmpty
	@Size(min = 8  , message = "password should contain 8 or more charater")
	private String password;
	@NotEmpty
	@Length(min = 10 , max = 100 , message = "the length of about section should be between 10-100")
	private String about;
}
