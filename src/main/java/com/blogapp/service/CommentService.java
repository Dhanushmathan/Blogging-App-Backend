package com.blogapp.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.blogapp.dto.CommentDto;
import com.blogapp.model.Comment;
import com.blogapp.model.Post;
import com.blogapp.model.User;
import com.blogapp.repository.CommentRepository;
import com.blogapp.repository.PostRepository;
import com.blogapp.repository.UserRepository;

@Service
public class CommentService {

	@Autowired
	private PostRepository postRepo;

	@Autowired
	private UserRepository userRepo;

	@Autowired
	private CommentRepository commentRepo;

	public CommentDto addComment(CommentDto dto, Long postId, Long userId) {

		Post post = postRepo.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));

		User user = userRepo.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));

		int commentCount = commentRepo.countByPostId(postId) + 1;
		Comment comment = Comment.builder().content(dto.getContent()).createdAt(LocalDateTime.now()).post(post)
				.user(user).commentCount(commentCount).build();

		Comment saved = commentRepo.save(comment);

		post.setCommentCount(commentCount);
		postRepo.save(post);

		return CommentDto.builder().id(saved.getId()).content(saved.getContent()).createdAt(saved.getCreatedAt())
				.postId(postId).userId(userId).commentCount(commentCount).username(user.getName())
				.profileImageUrl(user.getProfileImageUrl()).build();
	}

	public List<CommentDto> getCommentsByPost(Long postId) {

		return commentRepo.findByPostId(postId).stream()
				.map(c -> CommentDto.builder().id(c.getId()).content(c.getContent()).createdAt(c.getCreatedAt())
						.postId(postId).userId(c.getUser().getId()).username(c.getUser().getName())
						.profileImageUrl(c.getUser().getProfileImageUrl()).build())
				.toList();
	}

	public CommentDto updateComment(CommentDto dto,Long commentId, Long userId) {
		Comment comment = commentRepo.findById(commentId).orElseThrow(() -> new RuntimeException("Comment not found"));

		if (!comment.getUser().getId().equals(userId)) {
			throw new RuntimeException("You cannot edit this comment");
		}
		
		comment.setContent(dto.getContent());
	    comment.setCreatedAt(LocalDateTime.now());
		commentRepo.save(comment);

		return CommentDto.builder().id(comment.getId()).content(comment.getContent()).createdAt(comment.getCreatedAt())
				.postId(comment.getPost().getId()).userId(userId).commentCount(comment.getCommentCount())
				.username(comment.getUser().getName()).profileImageUrl(comment.getUser().getProfileImageUrl()).build();
	}

	public void deleteComment(Long commentId) {
		Comment comment = commentRepo.findById(commentId).orElseThrow(() -> new RuntimeException("Comment not found"));

		Long postId = comment.getPost().getId();

		commentRepo.deleteById(commentId);

		int updatedCount = commentRepo.countByPostId(postId);

		Post post = postRepo.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));

		post.setCommentCount(updatedCount);
		postRepo.save(post);
	}

}
