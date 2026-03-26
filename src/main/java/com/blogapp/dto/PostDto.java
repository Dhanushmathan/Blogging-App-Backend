package com.blogapp.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class PostDto {

	private Long id;
	private String title;
	private String content;
	private String imageUrl;
	private Integer likeCount;
	private Integer commentCount;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	private UserDto user;
	private CategoryDto category;
}
