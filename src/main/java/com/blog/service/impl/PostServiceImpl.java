package com.blog.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.blog.entities.Category;
import com.blog.entities.Post;
import com.blog.entities.Users;
import com.blog.exceptions.ResourceNotFoundException;
import com.blog.payloads.CommentDto;
import com.blog.payloads.PostDto;
import com.blog.payloads.PostResponse;
import com.blog.repositories.CategoryRepo;
import com.blog.repositories.CommentRepository;
import com.blog.repositories.PostRepository;
import com.blog.repositories.UserRepository;
import com.blog.service.PostService;

@Service
public class PostServiceImpl implements PostService{
	
	@Autowired
	PostRepository postRepository;
	@Autowired
	ModelMapper mapper;
	
	@Autowired
	CommentRepository commentRepository;
	
	@Autowired
	UserRepository userRepository;
	@Autowired
	CategoryRepo categoryRepo;
	
	@Override
	public PostDto createPost(PostDto postDto, Integer userId, Integer CategoryId) {
		
		Users users = userRepository.findById(userId)
				.orElseThrow(()->new ResourceNotFoundException("User", "User Id", userId)
						);
		Category category = categoryRepo.findById(CategoryId)
				.orElseThrow(()->new ResourceNotFoundException("Category", "Category Id", CategoryId)
						);
		Post posts = dtoToPost(postDto);
		posts.setImageName("default.png");
		posts.setAddDate(new Date());
		posts.setUsers(users);
		posts.setCategory(category);
		Post savedPost = postRepository.save(posts);
		return postToDTO(savedPost);
	}

	@Override
	public PostDto updatePost(PostDto postDto, Integer postId) {
		Post post = postRepository.findById(postId).orElseThrow(
				()->new ResourceNotFoundException("Post", "postId", postId)
				);
		post.setTitle(postDto.getTitle());
		post.setContent(postDto.getContent());
		post.setImageName(postDto.getImageName());
		Post updatePost = postRepository.save(post);
		return postToDTO(updatePost);
	}

	@Override
	public void deletePost(Integer postId) {
		Post post = postRepository.findById(postId).orElseThrow(
				()->new ResourceNotFoundException("Post", "postId", postId)
				);
		postRepository.delete(post);
	}

	@Override
	public List<PostDto> getAllPost() {
		List<Post> posts = postRepository.findAll();
		Set<CommentDto> commentDto=null;
		List<PostDto> postDtos =new ArrayList<>();
		for (Post post : posts) {
			 commentDto = post.getComment().stream().map(comment->this.mapper.map(comment, CommentDto.class)).collect(Collectors.toSet());
			 PostDto postToDTO = postToDTO(post);
			 postToDTO.setComments(commentDto);	 
			 postDtos.add(postToDTO);
		}
		return postDtos;
	}

	@Override
	public PostDto getPostById(Integer postId) {
		Post post = postRepository.findById(postId).orElseThrow(
				()->
				new ResourceNotFoundException("Post", "PostId", postId)
				);
		
		PostDto dtos = postToDTO(post);		
		Set<CommentDto> commentDto = post.getComment().stream().map(comment->this.mapper.map(comment, CommentDto.class)).collect(Collectors.toSet());		
		dtos.setComments(commentDto);		
		return dtos;
	}

	public PostDto postToDTO(Post post) {
		return mapper.map(post, PostDto.class);
	}
	
	public Post dtoToPost(PostDto dto) {
		return mapper.map(dto, Post.class);
	}

	@Override
	public List<PostDto> getPostsByCategory(Integer categoryId) {
		Category category = categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category", "CategoryId", categoryId));		
		List<Post> posts = postRepository.findByCategory(category);		
		List<PostDto> postDtos = posts.stream()
				.map(post->postToDTO(post)).collect(Collectors.toList());
		
		return postDtos;
	}

	@Override
	public List<PostDto> getPostByUsers(Integer usersId) {
	Users user = userRepository.findById(usersId).orElseThrow(()->new ResourceNotFoundException("User", "UserId", usersId));
		List<Post> posts = postRepository.findByUsers(user);
		List<PostDto> postDtos = posts.stream()
				.map(post->postToDTO(post)).collect(Collectors.toList());
		
		
		return postDtos;
	}

	@Override
	public List<PostDto> searchPosts(String keyword) {
		// TODO Auto-generated method stub
		List<Post> posts = this.postRepository.findByTitleContaining(keyword);
		List<PostDto> postdtos = posts.stream()
		.map(post ->postToDTO(post)
				).collect(Collectors.toList());
		return postdtos ;
	}

	@Override
	public List<PostDto> getAllPostUsingPagination(Integer pageNumber , Integer pageSize) {
		Pageable pageable = PageRequest.of(pageNumber, pageSize);
		Page<Post> page = postRepository.findAll(pageable);
		List<Post> posts = page.getContent();
		List<PostDto> dtos = posts.stream().map(post->postToDTO(post)).collect(Collectors.toList());
		return dtos;
	}
	
	@Override
	public PostResponse getAllPostUsingPaginationWithPostResponse(Integer pageNumber , Integer pageSize) {
		Pageable pageable = PageRequest.of(pageNumber, pageSize);		
		Page<Post> page = postRepository.findAll(pageable);
		List<Post> posts = page.getContent();		
		List<PostDto> dtos = posts.stream().map(post->postToDTO(post)).collect(Collectors.toList());		
		PostResponse postResponse = new PostResponse();
		postResponse.setContent(dtos);
		postResponse.setLastPage(page.isLast());
		postResponse.setPageNumber(page.getNumber());
		postResponse.setPageSize(page.getSize());
		postResponse.setTotalElements(page.getTotalElements());
		postResponse.setTotalPages(page.getTotalPages());
		return postResponse;
	}

	@Override
	public PostResponse getPostByCategoryWithPaginationMethod(Integer categoryId, Integer pageNumber , Integer pageSize) {
		Category category = categoryRepo.findById(categoryId).orElseThrow(()->new ResourceNotFoundException("Category", "CategoryId", categoryId));
		Pageable pageable = PageRequest.of(pageNumber, pageSize);
		Page<Post> page = postRepository.findByCategory(category,pageable);
		List<Post> posts = page.getContent();
		List<PostDto> dtos = posts.stream().map(post->postToDTO(post)).collect(Collectors.toList());
		PostResponse postResponse = new PostResponse();
		postResponse.setContent(dtos);
		postResponse.setLastPage(page.isLast());
		postResponse.setPageNumber(page.getNumber());
		postResponse.setPageSize(page.getSize());
		postResponse.setTotalElements(page.getTotalElements());
		postResponse.setTotalPages(page.getTotalPages());
		return postResponse;
	}

	@Override
	public PostResponse getPostByUsersWithPaginationMethod(Integer userId, Integer pageNumber , Integer pageSize) {
		Users users = userRepository.findById(userId).orElseThrow(()->new ResourceNotFoundException("Users", "User Id", userId));
		Pageable pageable = PageRequest.of(pageNumber, pageSize);
		Page<Post> page = postRepository.findByUsers(users,pageable);
		List<Post> posts = page.getContent();
		List<PostDto> dtos = posts.stream().map(post->postToDTO(post)).collect(Collectors.toList());
	
		PostResponse postResponse = new PostResponse();
		postResponse.setContent(dtos);
		postResponse.setLastPage(page.isLast());
		postResponse.setPageNumber(page.getNumber());
		postResponse.setPageSize(page.getSize());
		postResponse.setTotalElements(page.getTotalElements());
		postResponse.setTotalPages(page.getTotalPages());
		return postResponse;
	}
	@Override
	public PostResponse getAllPostUsingPaginationWithPostResponseInsorting(Integer pageNumber , Integer pageSize,String sortBy) {
		Sort sort = Sort.by(sortBy); 
		Pageable pageable = PageRequest.of(pageNumber, pageSize,sort);
		Page<Post> page = postRepository.findAll(pageable);
		List<Post> posts = page.getContent();
		List<PostDto> dtos = posts.stream().map(post->postToDTO(post)).collect(Collectors.toList());
		PostResponse postResponse = new PostResponse();
		postResponse.setContent(dtos);
		postResponse.setLastPage(page.isLast());
		postResponse.setPageNumber(page.getNumber());
		postResponse.setPageSize(page.getSize());
		postResponse.setTotalElements(page.getTotalElements());
		postResponse.setTotalPages(page.getTotalPages());
		return postResponse;
	}
	
	
	@Override
	public PostResponse getAllPostUsingPaginationWithPostResponseInsortingOrderBy(Integer pageNumber , Integer pageSize,String sortBy,String orderBy) {
		Sort sort =null;
		if (orderBy.equalsIgnoreCase("asc")) {
			sort = Sort.by(sortBy).ascending();
		}else {
			sort = Sort.by(sortBy).descending();
		}
		
		Pageable pageable = PageRequest.of(pageNumber, pageSize,sort);
		Page<Post> page = postRepository.findAll(pageable);
		List<Post> posts = page.getContent();
		List<PostDto> dtos = posts.stream().map(post->postToDTO(post)).collect(Collectors.toList());
		PostResponse postResponse = new PostResponse();
		postResponse.setContent(dtos);
		postResponse.setLastPage(page.isLast());
		postResponse.setPageNumber(page.getNumber());
		postResponse.setPageSize(page.getSize());
		postResponse.setTotalElements(page.getTotalElements());
		postResponse.setTotalPages(page.getTotalPages());
		return postResponse;
	}
	
}
