package com.blogapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blogapp.service.LikeService;

@RestController
@RequestMapping("/api/likes")
public class LikeController {

	@Autowired
	private LikeService likeService;

	@PostMapping("/{userId}/{postId}")
	public ResponseEntity<?> toggleLike(@PathVariable Long userId, @PathVariable Long postId) {
		int likeCount = likeService.toggleLike(userId, postId);
		return ResponseEntity.ok(likeCount);
	}

	@GetMapping("/isLiked/{postId}/{userId}")
	public ResponseEntity<Boolean> isLiked(@PathVariable Long postId, @PathVariable Long userId) {

		return ResponseEntity.ok(likeService.isPostLikedByUser(userId, postId));
	}

}
