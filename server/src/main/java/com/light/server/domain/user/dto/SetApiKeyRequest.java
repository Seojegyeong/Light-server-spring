package com.light.server.domain.user.dto;

import jakarta.validation.constraints.NotBlank;

public record SetApiKeyRequest(
        @NotBlank String apiKey
) {}
