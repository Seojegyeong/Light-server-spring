package com.light.server.domain.word.dto;

import com.light.server.domain.word.Word;

import java.time.LocalDateTime;
import java.util.List;

public record WordResponse(
        Long id,
        Long termId,
        String name,
        String category,
        String description,
        String example,
        List<String> aliases,
        LocalDateTime createdAt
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
