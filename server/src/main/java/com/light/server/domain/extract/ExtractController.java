package com.light.server.domain.extract;

import com.light.server.domain.extract.dto.ExtractRequest;
import com.light.server.domain.extract.dto.ExtractedTermResponse;
import com.light.server.domain.user.UserService;
import com.light.server.global.apiPayload.CustomResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/extract")
@RequiredArgsConstructor
public class ExtractController {

    private final ClaudeExtractService claudeExtractService;
    private final UserService userService;

    // POST /api/extract — 기사 텍스트에서 금융 용어를 추출해 목록 반환 (JWT 인증 필요)
    @PostMapping
    public ResponseEntity<CustomResponse<List<ExtractedTermResponse>>> extract(
            @Validated @RequestBody ExtractRequest request,
            Principal principal) {
        // JWT에서 추출한 이메일로 사용자의 Anthropic API 키 조회
        String apiKey = userService.getAnthropicApiKey(principal.getName());
        List<ExtractedTermResponse> terms = claudeExtractService.extractTerms(request.articleText(), apiKey);
        return ResponseEntity.ok(CustomResponse.onSuccess(terms));
    }
}
