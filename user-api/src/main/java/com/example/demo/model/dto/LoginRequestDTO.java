package com.example.demo.model.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginRequestDTO(
    @NotBlank(message = "O handle é obrigatório")
    String handle,

    @NotBlank(message = "A senha é obrigatória")
    String password
) {}