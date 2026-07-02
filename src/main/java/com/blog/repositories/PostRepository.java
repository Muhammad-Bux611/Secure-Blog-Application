package com.blog.repositories;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.blog.entities.Category;
import com.blog.entities.Post;
import com.blog.entities.Users;

@Repository
public interface PostRepository extends JpaRepository<Post, Integer>{

	List<Post> findByUsers(Users users);
	List<Post> findByCategory(Category category);
	List<Post> findByTitleContaining(String title);
	Page<Post> findByUsers(Users users,Pageable p);
	Page<Post> findByCategory(Category category,Pageable p);
}
