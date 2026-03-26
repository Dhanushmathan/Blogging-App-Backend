package com.blogapp.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.blogapp.dto.CategoryDto;
import com.blogapp.dto.PostDto;
import com.blogapp.dto.UserDto;
import com.blogapp.model.Category;
import com.blogapp.model.Post;
import com.blogapp.model.User;
import com.blogapp.repository.CategoryRepository;
import com.blogapp.repository.CommentRepository;
import com.blogapp.repository.LikeRepository;
import com.blogapp.repository.PostRepository;
import com.blogapp.repository.UserRepository;

@Service
public class PostService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PostRepository postRepository;

	@Autowired
	private CategoryRepository categoryRepository;

	@Autowired
	private CommentRepository commentRepo;

	@Autowired
	private LikeRepository likeRepo;

	@Autowired
	private ImageService imageService;

	public PostDto createPost(PostDto dto, MultipartFile image, Long userId, Integer categoryId) {
		User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
		Category category = categoryRepository.findById(categoryId)
				.orElseThrow(() -> new RuntimeException("Category not found"));

		String imageUrl = imageService.uploadImage(image);

		Post post = Post.builder().title(dto.getTitle()).content(dto.getContent()).imageUrl(imageUrl)
				.createdAt(LocalDateTime.now()).updatedAt(LocalDateTime.now()).user(user).category(category).build();
		Post saved = postRepository.save(post);

		return convertToDto(saved);
	}

	public PostDto updatePost(PostDto dto, MultipartFile image, Long userId) {
		Post post = postRepository.findById(userId).orElseThrow(() -> new RuntimeException("Post not found"));
		String imageUrl = imageService.uploadImage(image);
		post.setTitle(dto.getTitle());
		post.setContent(dto.getContent());
		post.setImageUrl(imageUrl);
		post.setUpdatedAt(LocalDateTime.now());

		Post updated = postRepository.save(post);

		return convertToDto(updated);
	}

	public void deletePost(Long postId) {
		postRepository.deleteById(postId);
	}

	public List<PostDto> getPostsByUserId(Long userId) {
		List<Post> posts = postRepository.findByUserId(userId);

		if (posts.isEmpty()) {
			throw new RuntimeException("No posts found for this user");
		}

		return posts.stream().map(this::convertToDto).collect(Collectors.toList());
	}

	public List<PostDto> getAllPosts() {

		return postRepository.findAll().stream().map(this::convertToDto).toList();

	}

	private PostDto convertToDto(Post post) {

		UserDto userDto = UserDto.builder().id(post.getUser().getId()).name(post.getUser().getName())
				.profileImageUrl(post.getUser().getProfileImageUrl()).build();

		CategoryDto categoryDto = CategoryDto.builder().id(post.getCategory().getId())
				.name(post.getCategory().getName()).build();

		return PostDto.builder().id(post.getId()).title(post.getTitle()).content(post.getContent())
				.imageUrl(post.getImageUrl()).createdAt(post.getCreatedAt()).updatedAt(post.getUpdatedAt())
				.likeCount(post.getLikeCount()).commentCount(post.getCommentCount()).user(userDto).category(categoryDto)
				.build();
	}

	public void updateCommentCount(Long postId) {
		Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));

		int count = commentRepo.countByPostId(postId);
		post.setCommentCount(count);

		postRepository.save(post);
	}

	public void updateLikeCount(Long postId) {
		Post post = postRepository.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));

		int count = likeRepo.countByPostId(postId);
		post.setLikeCount(count);

		postRepository.save(post);
	}

}
