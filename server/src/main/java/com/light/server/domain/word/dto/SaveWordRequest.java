package com.light.server.domain.word.dto;

import jakarta.validation.constraints.NotNull;

public record SaveWordRequest(
        @NotNull Long termId
) {}
