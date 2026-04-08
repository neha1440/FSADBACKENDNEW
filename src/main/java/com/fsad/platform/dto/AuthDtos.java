package com.fsad.platform.dto;

import com.fsad.platform.entity.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class AuthDtos {
    public record SignUpRequest(
            @NotBlank String name,
            @NotBlank @Email String email,
            @NotBlank String password,
            Role role
    ) {}

    public record SignInRequest(
            @NotBlank @Email String email,
            @NotBlank String password
    ) {}

    public record UserResponse(Long id, String name, String email, String role) {}
}
