package com.light.server.domain.word.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

@Schema(description = "단어 저장 요청")
public record SaveWordRequest(
        @Schema(description = "저장할 용어의 ID", example = "1")
        @NotNull Long termId
) {}
