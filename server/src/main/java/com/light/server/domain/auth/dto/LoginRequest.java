// 로그인 요청 데이터를 담는 DTO
package com.light.server.domain.auth.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor

public class LoginRequest {

    @NotBlank
    private String email;
    // 로그인은 이미 가입된 이메일이기 때문에 @Email 형식 검사 필요 없음

    @NotBlank
    private String password;
    // 비밀번호 길이 검사(@Size)도 불필요
}
