package com.light.server.domain.extract.dto;

import com.light.server.domain.term.Term;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(description = "추출된 금융 용어")
public record ExtractedTermResponse(
        @Schema(description = "용어 ID") Long id,
        @Schema(description = "용어명", example = "금리") String name,
        @Schema(description = "카테고리 (주식/채권/거시경제/파생상품/부동산/회계)", example = "거시경제") String category,
        @Schema(description = "용어 설명") String description,
        @Schema(description = "예문") String example,
        @Schema(description = "유사어 목록", example = "[\"이자율\", \"기준금리\"]") List<String> aliases
) {
    public static ExtractedTermResponse from(Term term) {
        return new ExtractedTermResponse(
                term.getId(),
                term.getName(),
                term.getCategory(),
                term.getDescription(),
                term.getExample(),
                term.getAliases()
        );
    }
}
