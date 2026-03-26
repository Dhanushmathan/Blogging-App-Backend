package com.blogapp.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.blogapp.dto.UserDto;
import com.blogapp.model.User;
import com.blogapp.repository.UserRepository;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private ModelMapper mapper;

	public User saveUser(User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepository.save(user);
	}

	public User loadUserByEmail(String email) {
		return userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found!"));
	}

	public UserDto createUser(UserDto dto) {
		User user = mapper.map(dto, User.class);
		userRepository.save(user);
		return mapper.map(user, UserDto.class);
	}

	public UserDto updateUser(Long id, UserDto dto) {
		User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found!"));
		user.setName(dto.getName());
		userRepository.save(user);
		return mapper.map(user, UserDto.class);
	}

	public UserDto getUser(Long id) {
		User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found!"));
		return mapper.map(user, UserDto.class);
	}

	public List<UserDto> getAllUsers() {
		return userRepository.findAll().stream().map(user -> mapper.map(user, UserDto.class)).toList();
	}

	public void deleteUser(Long id) {
		User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found!"));
		userRepository.delete(user);
	}

}
