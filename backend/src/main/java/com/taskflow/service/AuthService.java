package com.taskflow.service;
import com.taskflow.dto.AuthDtos.*;
import com.taskflow.model.User;
import com.taskflow.repository.UserRepository;
import com.taskflow.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class AuthService {
 private final UserRepository users;private final PasswordEncoder encoder;private final JwtService jwt;
 public AuthService(UserRepository users,PasswordEncoder encoder,JwtService jwt){this.users=users;this.encoder=encoder;this.jwt=jwt;}
 public AuthResponse register(RegisterRequest r){
  String email=r.email().trim().toLowerCase();if(users.existsByEmailIgnoreCase(email))throw new IllegalArgumentException("An account with this email already exists");
  User u=users.save(new User(r.name().trim(),email,encoder.encode(r.password())));return response(u);
 }
 public AuthResponse login(LoginRequest r){
  User u=users.findByEmailIgnoreCase(r.email().trim()).orElseThrow(()->new IllegalArgumentException("Invalid email or password"));
  if(!encoder.matches(r.password(),u.getPassword()))throw new IllegalArgumentException("Invalid email or password");return response(u);
 }
 private AuthResponse response(User u){return new AuthResponse(jwt.generate(u.getEmail()),u.getId(),u.getName(),u.getEmail());}
}
