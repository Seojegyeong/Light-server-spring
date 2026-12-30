package com.light.server.domain.user;

import com.light.server.domain.user.dto.SetApiKeyRequest;
import com.light.server.global.apiPayload.CustomResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@Tag(name = "사용자", description = "사용자 설정 API")
@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @Operation(summary = "Anthropic API 키 등록", description = "본인의 Anthropic API 키를 등록하거나 업데이트함. 용어 추출 기능 사용 전 필수.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "키 등록 성공"),
            @ApiResponse(responseCode = "401", description = "인증 실패")
    })
    @PutMapping("/me/api-key")
    public ResponseEntity<CustomResponse<Void>> setApiKey(
            @Validated @RequestBody SetApiKeyRequest request,
            Principal principal) {
        userService.setAnthropicApiKey(principal.getName(), request.apiKey());
        return ResponseEntity.ok(CustomResponse.onSuccess(null));
    }
}
