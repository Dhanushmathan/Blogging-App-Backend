package com.blogapp.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import com.blogapp.model.Like;

public interface LikeRepository extends JpaRepository<Like, Long> {
	boolean existsByUserIdAndPostId(Long userId, Long postId);

	int countByPostId(Long postId);
	
	@Transactional
	void deleteByUserIdAndPostId(Long userId, Long postId);
	
	Optional<Like> findByUserIdAndPostId(Long userId, Long postId);
}