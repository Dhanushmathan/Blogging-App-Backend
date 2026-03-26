package com.blogapp.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CommentDto {
	private Long id;
	private String content;
	private Integer commentCount;
	private LocalDateTime createdAt;
	private Long userId;
	private Long postId;
	private String username;
    private String profileImageUrl;
}