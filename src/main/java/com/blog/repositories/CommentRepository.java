package com.blog.repositories;

import java.util.Set;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.blog.entities.Comment;
import com.blog.entities.Post;
import com.blog.payloads.CommentDto;
@Repository
public interface CommentRepository extends JpaRepository<Comment, Integer>{
	
	Set<CommentDto> getByPost(Post post);

}
