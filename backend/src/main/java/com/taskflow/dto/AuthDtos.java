package com.taskflow.dto;
import jakarta.validation.constraints.*;
public class AuthDtos {
 public record RegisterRequest(@NotBlank @Size(max=60) String name,@NotBlank @Email String email,@NotBlank @Size(min=8,max=72) String password) {}
 public record LoginRequest(@NotBlank @Email String email,@NotBlank String password) {}
 public record AuthResponse(String token,String id,String name,String email) {}
}
