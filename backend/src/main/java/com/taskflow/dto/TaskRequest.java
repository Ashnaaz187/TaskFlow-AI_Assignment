package com.taskflow.dto;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
public record TaskRequest(@NotBlank @Size(max=120) String title,@Size(max=2000) String description,
 @NotBlank String priority,@NotBlank String status,@Size(max=60) String category,LocalDate deadline) {}
