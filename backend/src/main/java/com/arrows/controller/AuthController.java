package com.arrows.controller;

import com.arrows.entity.User;
import com.arrows.model.LoginRequest;
import com.arrows.model.LoginResponse;
import com.arrows.model.SignupRequest;
import com.arrows.service.UserService;
import jakarta.validation.Valid;
import java.util.Optional;
import java.util.UUID;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AuthController {

  private final UserService userService;

  public AuthController(UserService userService) {
    this.userService = userService;
  }

  @PostMapping("/login")
  public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
    Optional<User> user = userService.findByEmail(request.getEmail());
    if (user.isEmpty() || !user.get().getPassword().equals(request.getPassword())) {
      return ResponseEntity.status(401).build();
    }
    String token = "token-" + UUID.randomUUID();
    return ResponseEntity.ok(new LoginResponse(token, user.get().getEmail()));
  }

  @PostMapping("/signup")
  public ResponseEntity<LoginResponse> signup(@Valid @RequestBody SignupRequest request) {
    if (userService.findByEmail(request.getEmail()).isPresent()) {
      return ResponseEntity.status(409).build();
    }
    User created = userService.createIfNotExists(request.getEmail(), request.getPassword());
    String token = "token-" + UUID.randomUUID();
    return ResponseEntity.ok(new LoginResponse(token, created.getEmail()));
  }
}
