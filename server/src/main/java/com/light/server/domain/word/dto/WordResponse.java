package com.light.server.domain.word.dto;

import com.light.server.domain.word.Word;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "단어장 용어 응답")
public record WordResponse(
        @Schema(description = "단어장 항목 ID") Long id,
        @Schema(description = "용어 ID") Long termId,
        @Schema(description = "용어명", example = "금리") String name,
        @Schema(description = "카테고리", example = "거시경제") String category,
        @Schema(description = "용어 설명") String description,
        @Schema(description = "예문") String example,
        @Schema(description = "유사어 목록") List<String> aliases,
        @Schema(description = "저장 일시") LocalDateTime createdAt
) {
    public static WordResponse from(Word word) {
        return new WordResponse(
                word.getId(),
                word.getTerm().getId(),
                word.getTerm().getName(),
                word.getTerm().getCategory(),
                word.getTerm().getDescription(),
                word.getTerm().getExample(),
                word.getTerm().getAliases(),
                word.getCreatedAt()
        );
    }
}
