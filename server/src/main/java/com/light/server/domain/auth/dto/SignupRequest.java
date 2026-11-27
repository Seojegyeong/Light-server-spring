// 회원가입 요청 데이터를 담는 DTO
package com.light.server.domain.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Getter // 모든 필드의 getter 메서드를 자동 생성
@NoArgsConstructor // 파라미터 없는 기본 생성자를 자동 생성

public class SignupRequest {

    @NotBlank // 빈 문자열, 공백만 있는 문자열 거부
    @Email // 이메일 형식 검사(@ 없으면 거부)
    private String email;

    @NotBlank
    @Size(min = 8) // 8자 미만이면 거부
    private String password;
}
