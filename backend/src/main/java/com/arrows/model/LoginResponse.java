package com.arrows.model;

public class LoginResponse {
  private String token;
  private String email;
  private String role = "user";

  public LoginResponse(String token, String email) {
    this.token = token;
    this.email = email;
  }

  public String getToken() { return token; }
  public void setToken(String token) { this.token = token; }

  public String getEmail() { return email; }
  public void setEmail(String email) { this.email = email; }

  public String getRole() { return role; }
  public void setRole(String role) { this.role = role; }
}
