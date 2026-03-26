package com.blogapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blogapp.dto.CommentDto;
import com.blogapp.service.CommentService;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

	@Autowired
	private CommentService commentService;

	@PostMapping("/post/{postId}/user/{userId}")
	public CommentDto createComment(@RequestBody CommentDto dto, @PathVariable Long postId, @PathVariable Long userId) {
		return commentService.addComment(dto, postId, userId);
	}

	@GetMapping("/post/{postId}")
	public ResponseEntity<List<CommentDto>> getComments(@PathVariable Long postId) {
		return ResponseEntity.ok(commentService.getCommentsByPost(postId));
	}

	@PutMapping("/{commentId}/user/{userId}")
	public ResponseEntity<CommentDto> updateComment(@RequestBody CommentDto dto, @PathVariable Long commentId,
			@PathVariable Long userId) {
		return ResponseEntity.ok(commentService.updateComment(dto, commentId, userId));
	}

	@DeleteMapping("/{commentId}")
	public String deleteComment(@PathVariable Long commentId) {
		commentService.deleteComment(commentId);
		return "Comment deleted successfully!";
	}
}
