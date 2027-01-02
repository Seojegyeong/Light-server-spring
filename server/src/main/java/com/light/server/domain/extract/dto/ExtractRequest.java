package com.light.server.domain.extract.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

@Schema(description = "용어 추출 요청")
public record ExtractRequest(
        @Schema(description = "분석할 금융 뉴스 기사 본문", example = "삼성전자 주가가 급등하며 코스피 지수가 반등했다. 이는 미국 연준의 금리 동결 결정에 따른 것으로...")
        @NotBlank String articleText
) {}
