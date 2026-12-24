package com.light.server.domain.extract.dto;

import jakarta.validation.constraints.NotBlank;

public record ExtractRequest(
        @NotBlank String articleText
) {}
