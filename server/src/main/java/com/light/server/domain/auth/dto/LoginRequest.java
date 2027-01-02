// 로그인 요청 데이터를 담는 DTO
package com.light.server.domain.auth.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Schema(description = "로그인 요청")
@Getter
@NoArgsConstructor
public class LoginRequest {

    @Schema(description = "가입한 이메일 주소", example = "user@example.com")
    @NotBlank
    private String email;

    @Schema(description = "비밀번호", example = "password123")
    @NotBlank
    private String password;
}
