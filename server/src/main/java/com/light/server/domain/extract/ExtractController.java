package com.light.server.domain.extract;

import com.light.server.domain.extract.dto.ExtractRequest;
import com.light.server.domain.extract.dto.ExtractedTermResponse;
import com.light.server.domain.user.UserService;
import com.light.server.global.apiPayload.CustomResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

@Tag(name = "용어 추출", description = "Claude AI 기반 금융 용어 추출 API")
@RestController
@RequestMapping("/api/extract")
@RequiredArgsConstructor
public class ExtractController {

    private final ClaudeExtractService claudeExtractService;
    private final UserService userService;

    @Operation(summary = "금융 용어 추출", description = "뉴스 기사 텍스트를 분석하여 금융 용어 목록을 추출함. 사전에 Anthropic API 키 등록 필요.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "추출 성공"),
            @ApiResponse(responseCode = "401", description = "인증 실패"),
            @ApiResponse(responseCode = "422", description = "Anthropic API 키 미등록")
    })
    @PostMapping
    public ResponseEntity<CustomResponse<List<ExtractedTermResponse>>> extract(
            @Validated @RequestBody ExtractRequest request,
            Principal principal) {
        String apiKey = userService.getAnthropicApiKey(principal.getName());
        List<ExtractedTermResponse> terms = claudeExtractService.extractTerms(request.articleText(), apiKey);
        return ResponseEntity.ok(CustomResponse.onSuccess(terms));
    }
}
