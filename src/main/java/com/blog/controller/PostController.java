package com.blog.controller;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.blog.configuration.AppConstants;
import com.blog.payloads.ApiResponse;
import com.blog.payloads.PostDto;
import com.blog.payloads.PostResponse;
import com.blog.service.FileService;
import com.blog.service.PostService;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api")
public class PostController {

	@Autowired
	PostService postService;
	
	@Autowired
	FileService fileService;
	@Value("${project.image}")
	private String path ;
	
	
	@PostMapping("/user/{userId}/category/{categoryId}/posts")
	public ResponseEntity<PostDto> createPost(@RequestBody PostDto dto
			,@PathVariable Integer userId, @PathVariable Integer categoryId
			){
		PostDto postDto = postService.createPost(dto, userId, categoryId);
		
		return new ResponseEntity<PostDto>(postDto, HttpStatus.CREATED);
	}
	
	@GetMapping("/user/{userId}/posts")
	public ResponseEntity<List<PostDto>> getAllPostByUsers(@PathVariable Integer userId){
		
		List<PostDto> posts =  postService.getPostByUsers(userId);
		
		return new ResponseEntity<List<PostDto>>(posts,HttpStatus.OK);
	}
	
	@GetMapping("/user/{userId}/postsWithPagination")
	public ResponseEntity<PostResponse> getAllPostByUsersWithPaginationn(@PathVariable Integer userId,
			@RequestParam( defaultValue = "0", required = false) Integer pageNumber,
			@RequestParam( defaultValue = "5", required = false) Integer pageSize
			){
		
		PostResponse byUsersWithPaginationMethod = postService.getPostByUsersWithPaginationMethod(userId, pageNumber, pageSize);
		return new ResponseEntity<PostResponse>(byUsersWithPaginationMethod,HttpStatus.OK);
	}
	
	@GetMapping("/category/{categoryId}/postsWithPagination")
	public ResponseEntity<PostResponse> getAllPostByCategoryWithPaginationn(@PathVariable Integer categoryId,
			@RequestParam(defaultValue = "0", required = false) Integer pageNumber,
			@RequestParam(defaultValue = "5", required = false) Integer pageSize
			){
		
		PostResponse byCategoryWithPaginationMethod = postService.getPostByCategoryWithPaginationMethod(categoryId, pageNumber, pageSize);
		return new ResponseEntity<PostResponse>(byCategoryWithPaginationMethod,HttpStatus.OK);
	}
	@GetMapping("/category/{categoryId}/posts")
	public ResponseEntity<List<PostDto>> getAllPostByCategory(@PathVariable Integer categoryId){
		
		List<PostDto> posts =  postService.getPostsByCategory(categoryId);
		
		return new ResponseEntity<List<PostDto>>(posts,HttpStatus.OK);
	}
	
	@GetMapping("/posts")
	public ResponseEntity<List<PostDto>> getAllPost(){
		List<PostDto> postDto = postService.getAllPost();
		return new ResponseEntity<List<PostDto>>(postDto, HttpStatus.OK);
	}
	
	@GetMapping("/posts/{postId}")
	public ResponseEntity<PostDto> getPostById(@PathVariable Integer postId){
		PostDto postDto = postService.getPostById(postId);
		return new ResponseEntity<PostDto>(postDto, HttpStatus.OK);
	}
	
	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping("/posts/{postId}")
	public ResponseEntity<ApiResponse> deletePostBId(@PathVariable Integer postId){
		
		postService.deletePost(postId);
		return new ResponseEntity<ApiResponse>(new ApiResponse("Post successfully deleted", true),HttpStatus.OK);
	}
	
	@PutMapping("/posts/{postId}")
	public ResponseEntity<PostDto> updatePost(@RequestBody PostDto dto , @PathVariable Integer postId){
		PostDto updatePost = postService.updatePost(dto, postId);
		return new ResponseEntity<PostDto>(updatePost, HttpStatus.OK);
	}
	
	@GetMapping("/postsWithPage")
	public ResponseEntity<List<PostDto>> getAllPostWithPage(
			@RequestParam( defaultValue = "0", required = false) Integer pageNumber,
			@RequestParam( defaultValue = "5", required = false) Integer pageSize
			){
		
		List<PostDto> postDto = postService.getAllPostUsingPagination(pageNumber,pageSize);
		return new ResponseEntity<List<PostDto>>(postDto, HttpStatus.OK);
	}

	
	@GetMapping("/postsWithPageUsingPostResponse")
	public ResponseEntity<PostResponse> getAllPostWithPageWithPostResponse(
			@RequestParam(defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
			@RequestParam(defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize
			
			){
		PostResponse paginationWithPostResponse = postService.getAllPostUsingPaginationWithPostResponse(pageNumber, pageSize);
		return new ResponseEntity<PostResponse>(paginationWithPostResponse, HttpStatus.OK);
	}
	
	@GetMapping("/postsWithPageUsingPostResponseInSorting")
	public ResponseEntity<PostResponse> getAllPostWithPageWithPostResponseInSorting(
			@RequestParam(defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
			@RequestParam(defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize,
			@RequestParam(defaultValue = AppConstants.SORT_BY, required = false) String sortBy
			
			){
		PostResponse paginationWithPostResponse = postService.getAllPostUsingPaginationWithPostResponseInsorting(pageNumber, pageSize,sortBy);
		return new ResponseEntity<PostResponse>(paginationWithPostResponse, HttpStatus.OK);
	}

	@GetMapping("/postsWithPageUsingPostResponseInSortingOrderBy")
	public ResponseEntity<PostResponse> getAllPostWithPageWithPostResponseInSortingOrderBy(
			@RequestParam(defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
			@RequestParam(defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize,
			@RequestParam(defaultValue = AppConstants.SORT_BY, required = false) String sortBy,
			@RequestParam(defaultValue = AppConstants.ORDER_BY, required = false) String orderBy
					){
		PostResponse paginationWithPostResponse = postService.getAllPostUsingPaginationWithPostResponseInsortingOrderBy(pageNumber, pageSize,sortBy,orderBy);
		return new ResponseEntity<PostResponse>(paginationWithPostResponse, HttpStatus.OK);
	}
	
	@GetMapping("/posts/search/{keywords}")
	public ResponseEntity<List<PostDto>> searchPostsByTitle(@PathVariable String keywords){
		
		 List<PostDto> result = postService.searchPosts(keywords);
		 
		 return new ResponseEntity<List<PostDto>>(result, HttpStatus.OK);
		
	}
	
	@PostMapping("/post/image/upload/{postId}")
	public ResponseEntity<PostDto> uploadPostImage(@PathVariable  Integer postId,
			@RequestParam("image") MultipartFile file
			) throws IOException{
			
		PostDto postDto = postService.getPostById(postId);
		
		String image = this.fileService.uploadImage(path, file);
			postDto.setImageName(image);
			PostDto updatePost = postService.updatePost(postDto, postId);
			
			return new ResponseEntity<>(updatePost,HttpStatus.OK);
		
	}
	
	
	@GetMapping(value = "/post/image/{imageName}", produces = MediaType.IMAGE_JPEG_VALUE)
	public void downloadImage(
			@PathVariable String imageName , HttpServletResponse response
			) throws IOException {
		InputStream resource = fileService.getResource(path, imageName);
		response.setContentType(MediaType.IMAGE_JPEG_VALUE);
		org.springframework.util.StreamUtils.copy(resource, response.getOutputStream());
	}
	
}
