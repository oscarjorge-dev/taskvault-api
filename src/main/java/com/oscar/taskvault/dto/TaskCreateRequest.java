package com.oscar.taskvault.dto;

import jakarta.validation.constraints.NotBlank;

public record TaskCreateRequest(
        @NotBlank(message = "Title é obrigatório")
        String title,
        String description
) {}