// 회원가입·로그인 HTTP 요청을 받아 AuthService에 위임하는 컨트롤러
package com.light.server.domain.auth;

import com.light.server.domain.auth.dto.LoginRequest;
import com.light.server.domain.auth.dto.LoginResponse;
import com.light.server.domain.auth.dto.SignupRequest;
import com.light.server.global.apiPayload.CustomResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "인증", description = "회원가입 및 로그인 API")
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @Operation(summary = "회원가입")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "회원가입 성공"),
            @ApiResponse(responseCode = "409", description = "이미 사용 중인 이메일")
    })
    @SecurityRequirements // 인증 불필요 — 전역 Bearer 설정에서 제외
    @PostMapping("/signup")
    public ResponseEntity<CustomResponse<Void>> signup(@Validated @RequestBody SignupRequest request) {
        authService.signup(request);
        return ResponseEntity.ok(CustomResponse.onSuccess(null));
    }

    @Operation(summary = "로그인", description = "성공 시 JWT 토큰 반환")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "로그인 성공"),
            @ApiResponse(responseCode = "401", description = "이메일 또는 비밀번호 불일치")
    })
    @SecurityRequirements
    @PostMapping("/login")
    public ResponseEntity<CustomResponse<LoginResponse>> login(@Validated @RequestBody LoginRequest request) {
        return ResponseEntity.ok(CustomResponse.onSuccess(authService.login(request)));
    }
}
