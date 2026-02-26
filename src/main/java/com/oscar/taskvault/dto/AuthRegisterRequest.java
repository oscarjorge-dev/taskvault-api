package com.oscar.taskvault.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthRegisterRequest(
        @Email @NotBlank String email,
        @NotBlank @Size(min = 6) String password
) {}