package com.blogapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.blogapp.model.Like;
import com.blogapp.model.Post;
import com.blogapp.repository.LikeRepository;
import com.blogapp.repository.PostRepository;
import com.blogapp.repository.UserRepository;

@Service
public class LikeService {

	@Autowired
	private LikeRepository likeRepo;

	@Autowired
	private PostRepository postRepo;

	@Autowired
	private UserRepository userRepo;

	@Transactional
	public int toggleLike(Long userId, Long postId) {
		Post post = postRepo.findById(postId).orElseThrow(() -> new RuntimeException("Post not found"));
		if (likeRepo.existsByUserIdAndPostId(userId, postId)) {
			likeRepo.deleteByUserIdAndPostId(userId, postId);
		} else {
			Like like = new Like();
			like.setUser(userRepo.findById(userId).orElseThrow());
			like.setPost(postRepo.findById(postId).orElseThrow());
			likeRepo.save(like);
		}
		int likeCount = likeRepo.countByPostId(postId);

		post.setLikeCount(likeCount);
		postRepo.save(post);
		return likeCount;
	}

	public boolean isPostLikedByUser(Long userId, Long postId) {
		return likeRepo.existsByUserIdAndPostId(userId, postId);
	}
}
