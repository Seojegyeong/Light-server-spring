package com.light.server.domain.user;

import com.light.server.domain.user.dto.SetApiKeyRequest;
import com.light.server.global.apiPayload.CustomResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // PUT /api/users/me/api-key — Anthropic API 키 등록 및 업데이트 (JWT 인증 필요)
    @PutMapping("/me/api-key")
    public ResponseEntity<CustomResponse<Void>> setApiKey(
            @Validated @RequestBody SetApiKeyRequest request,
            Principal principal) {
        userService.setAnthropicApiKey(principal.getName(), request.apiKey());
        return ResponseEntity.ok(CustomResponse.onSuccess(null));
    }
}
