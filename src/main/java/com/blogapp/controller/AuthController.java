package com.blogapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blogapp.dto.LoginResponse;
import com.blogapp.model.User;
import com.blogapp.service.UserService;
import com.blogapp.util.JwtUtil;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("http://localhost:5173")
public class AuthController {

	private final PasswordEncoder passwordEncoder;

	@Autowired
	private UserService userService;

	@Autowired
	private JwtUtil jwtUtil;

	AuthController(PasswordEncoder passwordEncoder) {
		this.passwordEncoder = passwordEncoder;
	}

	@PostMapping("/register")
	public String register(@RequestBody User user) {
		userService.saveUser(user);
		return "User Registered Successfully!";
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody User loginUser) {
		User user = userService.loadUserByEmail(loginUser.getEmail());
		if (user != null && passwordEncoder.matches(loginUser.getPassword(), user.getPassword())) {
			String token = jwtUtil.generateToken(user.getEmail());
			return ResponseEntity.ok(new LoginResponse(token, user));
		} else {
			return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
		}
	}
}
