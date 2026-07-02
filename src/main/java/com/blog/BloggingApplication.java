package com.blog;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.blog.configuration.AppConstants;
import com.blog.entities.Role;
import com.blog.repositories.RoleRepo;

@SpringBootApplication
public class BloggingApplication implements CommandLineRunner{

	@Autowired
	PasswordEncoder encoder;
	@Autowired
	RoleRepo roleRepo;
	
	public static void main(String[] args) {
		SpringApplication.run(BloggingApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println(encoder.encode("baloch32"));
		try {
		Role role = new Role();
		role.setRoleId(AppConstants.ADMIN_USER);
		role.setRoleName("ROLE_ADMIN");
		Role role1 = new Role();
		role1.setRoleId(AppConstants.NORMAL_USER);
		role1.setRoleName("ROLE_NORMAL");
		
		List<Role> list = List.of(role,role1);
		
		List<Role> saveAll = roleRepo.saveAll(list);
		
		}catch (Exception e) {
			e.printStackTrace();
		}
	}

}
