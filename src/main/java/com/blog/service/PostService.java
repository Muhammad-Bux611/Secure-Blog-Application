package com.blog.service;

import java.util.List;

import com.blog.payloads.PostDto;
import com.blog.payloads.PostResponse;

public interface PostService {


	PostDto createPost(PostDto postDto, Integer userId, Integer CategoryId);
	PostDto updatePost(PostDto postDto,Integer postId);
	void deletePost(Integer postId);
	List<PostDto> getAllPost();
	PostDto getPostById(Integer postId);
	List<PostDto> getPostsByCategory(Integer categoryId);
	List<PostDto> getPostByUsers(Integer userId);
	List<PostDto> searchPosts(String keyword);
	List<PostDto> getAllPostUsingPagination(Integer pageNumber, Integer pageSize);
	PostResponse getAllPostUsingPaginationWithPostResponse(Integer pageNumber, Integer pageSize);
	PostResponse getPostByUsersWithPaginationMethod(Integer userId, Integer pageNumber , Integer pageSize);
	PostResponse getPostByCategoryWithPaginationMethod(Integer categoryId, Integer pageNumber , Integer pageSize);
	PostResponse getAllPostUsingPaginationWithPostResponseInsorting(Integer pageNumber, Integer pageSize,String sortBy);
	PostResponse getAllPostUsingPaginationWithPostResponseInsortingOrderBy(Integer pageNumber, Integer pageSize,String sortBy,String orderBy);
}
