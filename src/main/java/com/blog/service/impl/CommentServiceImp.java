package com.blog.service.impl;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blog.entities.Comment;
import com.blog.entities.Post;
import com.blog.entities.Users;
import com.blog.exceptions.ResourceNotFoundException;
import com.blog.payloads.CommentDto;
import com.blog.repositories.CommentRepository;
import com.blog.repositories.PostRepository;
import com.blog.repositories.UserRepository;
import com.blog.service.CommentService;
@Service
public class CommentServiceImp implements CommentService {
	
	@Autowired
	CommentRepository commentRepository;
	@Autowired
	PostRepository postRepository;
	@Autowired
	ModelMapper mapper;
	@Autowired
	UserRepository userRepository;
	@Override
	public CommentDto createComment(CommentDto dto, Integer postId,Integer userId) {
		
		Post post = postRepository.findById(postId).orElseThrow(()->new ResourceNotFoundException("Post","PostId", postId));
		Users user = userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("User","UserId", userId));
		Comment comment = dtoToComment(dto);
		comment.setUsers(user);
		comment.setPost(post);
		Comment savedComment = commentRepository.save(comment);
		return commentToDto(savedComment);
	}
	@Override
	public void deleteComment(Integer commentId) {
		Comment comment = commentRepository.findById(commentId).orElseThrow(()->new ResourceNotFoundException("Comment","commentId", commentId));
		commentRepository.delete(comment);
	}
	
	public CommentDto commentToDto(Comment comment) {
		return mapper.map(comment, CommentDto.class);
	}

	public Comment dtoToComment(CommentDto commentDto) {
		return mapper.map(commentDto, Comment.class);
	}
}
