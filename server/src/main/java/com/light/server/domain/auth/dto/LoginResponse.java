// 로그인 성공 시 JWT 토큰을 담아 반환하는 DTO
package com.light.server.domain.auth.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor // 모든 필드를 받는 생성자를 자동 생성

public class LoginResponse {
    private  String token;
}
