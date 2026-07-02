package com.blog.service;

import com.blog.payloads.CommentDto;

public interface CommentService {

	CommentDto createComment(CommentDto dto,Integer postId,Integer userId);
	void deleteComment(Integer commentId);
	
}
