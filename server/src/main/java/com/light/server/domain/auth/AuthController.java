// 회원가입·로그인 HTTP 요청을 받아 AuthService에 위임하는 컨트롤러
package com.light.server.domain.auth;

import com.light.server.domain.auth.dto.LoginRequest;
import com.light.server.domain.auth.dto.LoginResponse;
import com.light.server.domain.auth.dto.SignupRequest;
import com.light.server.global.apiPayload.CustomResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController      // JSON 응답을 반환하는 REST 컨트롤러로 등록
@RequestMapping("/api/auth") // 모든 경로 앞에 /api/auth 접두사 적용
@RequiredArgsConstructor     // final 필드를 받는 생성자를 자동 생성해 의존성 주입

public class AuthController {

    private final AuthService authService;

    // POST /api/auth/signup
    // 회원가입 요청 처리 - 성공 시 200 OK (반환 데이터 없음)
    @PostMapping("/signup")
    public ResponseEntity<CustomResponse<Void>> signup(@Validated @RequestBody SignupRequest request) {
        authService.signup(request);
        return ResponseEntity.ok(CustomResponse.onSuccess(null));
    }

    // POST /api/auth/login
    // 로그인 요청 처리 - 성공 시 200 OK + JWT 토큰 반환
    @PostMapping("/login")
    public ResponseEntity<CustomResponse<LoginResponse>> login(@Validated @RequestBody LoginRequest request) {
        return ResponseEntity.ok(CustomResponse.onSuccess(authService.login(request)));
    }
}
