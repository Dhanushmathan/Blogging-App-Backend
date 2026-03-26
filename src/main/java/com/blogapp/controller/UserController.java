package com.blogapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.blogapp.dto.UserDto;
import com.blogapp.model.User;
import com.blogapp.repository.UserRepository;
import com.blogapp.service.ImageService;
import com.blogapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

	@Autowired
	private UserService userService;

	@Autowired
	private ImageService imageService;

	@Autowired
	private UserRepository userRepository;

	@PostMapping("/")
	public ResponseEntity<UserDto> create(@RequestBody UserDto dto) {
		UserDto res = (UserDto) userService.createUser(dto);
		return new ResponseEntity<UserDto>(res, HttpStatus.CREATED);
	}

	@PutMapping("/{id}")
	public ResponseEntity<UserDto> update(@PathVariable Long id, @RequestBody UserDto dto) {
		UserDto res = (UserDto) userService.updateUser(id, dto);
		return ResponseEntity.ok(res);
	}

	@GetMapping("/{id}")
	public ResponseEntity<UserDto> getOne(@PathVariable Long id) {
		UserDto res = (UserDto) userService.getUser(id);
		return ResponseEntity.ok(res);
	}

	@GetMapping("/")
	public ResponseEntity<List<UserDto>> getAll() {
		return ResponseEntity.ok(userService.getAllUsers());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<String> delete(@PathVariable Long id) {
		userService.deleteUser(id);
		return ResponseEntity.ok("User Deleted Successfully");
	}

	@PostMapping("/{userId}/profile-image")
	public ResponseEntity<?> uploadProfileImage(@PathVariable Long userId, @RequestParam("image") MultipartFile file) {
		User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
		String url = imageService.uploadImage(file);

//		UserDto user = userService.getUser(userId);
//		user.setProfileImageUrl(url);
//		userService.updateUser(userId, user);

		user.setProfileImageUrl(url);
		userRepository.save(user);

		return ResponseEntity.ok(url);
	}

}
