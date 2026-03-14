package com.example.demo.service;

import com.example.demo.dto.RegisterRequest;
import com.example.demo.entity.Role;
import com.example.demo.entity.User;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

  private final UserRepository userRepository;
  private final PasswordEncoder encoder;

  public UserService(UserRepository userRepository, PasswordEncoder encoder) {
    this.userRepository = userRepository;
	  this.encoder = encoder;
  }

  public User findByUsername(String username) {
    return userRepository.findByUsername(username)
        .orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado: " + username));
  }

  public User findById(Long id) {
    return userRepository.findById(id)
        .orElseThrow(() -> new ResourceNotFoundException("Usuario", id));
  }

  public boolean existsByUsername(String username) {
	return userRepository.existsByUsername(username);
  }

  public List<User> findAll() {
    return userRepository.findAll();
  }

  public User saveAdmin (RegisterRequest request) {
	  User user = new User();
	  user.setUsername(request.getUsername());
	  user.setEmail(request.getEmail());
	  user.setPassword(encoder.encode(request.getPassword()));
	  user.setRole(Role.ADMIN);
	return userRepository.save(user);
  }
}
