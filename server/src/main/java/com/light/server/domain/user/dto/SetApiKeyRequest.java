package com.light.server.domain.user.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "Anthropic API 키 등록 요청")
public record SetApiKeyRequest(
        @Schema(description = "Anthropic API 키", example = "sk-ant-api03-...")
        @NotBlank String apiKey
) {}
