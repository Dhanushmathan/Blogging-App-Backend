package com.blogapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.blogapp.model.Comment;

public interface CommentRepository extends JpaRepository<Comment, Long> {

	int countByPostId(Long postId);

	 List<Comment> findByPostId(Long postId);

}
