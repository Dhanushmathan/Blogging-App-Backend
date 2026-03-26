package com.blogapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.blogapp.dto.PostDto;
import com.blogapp.service.ImageService;
import com.blogapp.service.PostService;

@RestController
@RequestMapping("/api/posts")
public class PostController {

	@Autowired
	private PostService postService;

	@Autowired
	private ImageService imageService;

	@PostMapping("/{userId}/{categoryId}")
	public PostDto createPost(@RequestParam("title") String title, @RequestParam("content") String content,
			@RequestPart("postImage") MultipartFile image, @PathVariable Long userId,
			@PathVariable Integer categoryId) {
		PostDto dto = new PostDto();
		dto.setTitle(title);
		dto.setContent(content);
		return postService.createPost(dto, image, userId, categoryId);
	}

	@PutMapping("/{userId}")
	public PostDto updatePost(@RequestParam("title") String title, @RequestParam("content") String content,
			@RequestPart("postImage") MultipartFile image, @PathVariable Long userId) {
		PostDto dto = new PostDto();
		dto.setTitle(title);
		dto.setContent(content);
		return postService.updatePost(dto, image, userId);
	}

	@DeleteMapping("/{postId}")
	public String deletePost(@PathVariable Long postId) {
		postService.deletePost(postId);
		return "Post deleted successfully";
	}

	@GetMapping("/user/{userId}")
	public ResponseEntity<List<PostDto>> getPostsByUser(@PathVariable Long userId) {
	    return ResponseEntity.ok(postService.getPostsByUserId(userId));
	}

	@GetMapping("/")
	public List<PostDto> getAllPosts() {
		return postService.getAllPosts();
	}

//	@PostMapping("/{postId}/image")
//	public ResponseEntity<?> uploadPostImage(@PathVariable Long postId, @RequestParam("image") MultipartFile file) {
//		String url = imageService.uploadImage(file);
//		PostDto post = postService.getPostById(postId);
//		post.setImageUrl(url);
//		postService.updatePost(post, postId);
//		return ResponseEntity.ok("Post Image Uploaded Successfully: " + url);
//	}
}
