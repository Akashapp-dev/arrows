package com.arrows.service;

import com.arrows.entity.User;
import com.arrows.repository.UserRepository;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
  private final UserRepository userRepository;

  public UserService(UserRepository userRepository) {
    this.userRepository = userRepository;
  }

  public Optional<User> findByEmail(String email) {
    return userRepository.findByEmail(email);
  }

  @Transactional
  public User createIfNotExists(String email, String password) {
    return userRepository.findByEmail(email).orElseGet(() -> {
      User user = new User();
      user.setEmail(email);
      user.setPassword(password);
      return userRepository.save(user);
    });
  }
}
