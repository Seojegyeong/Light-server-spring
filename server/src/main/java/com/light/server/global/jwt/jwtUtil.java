// JWT 토큰 생성, 추출, 검증을 담당하는 유틸리티 클래스
package com.light.server.global.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component // Spring이 객체를 하나 만들어 관리 (다른 곳에서 주입 가능)

public class JwtUtil {

    private final String secret;    // 서명에 사용할 시크릿 키
    private final long expiration;  // 토큰 만료 시간

    // 생성자: 설정 파일 값을 받아 필드에 저장
    public JwtUtil(
            @Value("${jwt.secret}") String secret,       // 설정의 jwt.secret 값 주입
            @Value("${jwt.expiration}") long expiration  // 설정의 jwt.expiration 값 주입
    ) {
        this.secret = secret;          // 시크릿 키 저장
        this.expiration = expiration;  // 만료 시간 저장
    }

    // 이메일을 담은 JWT 토큰 만들기
    public String generateToken(String email) {
        return Jwts.builder()
                .subject(email)                                                        // 토큰 주체 = 이메일
                .issuedAt(new Date())                                                  // 발급 시간 = 지금
                .expiration(new Date(System.currentTimeMillis() + expiration))         // 만료 시각 = 지금 + 유효 기간
                .signWith(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8))) // 시크릿 키로 서명
                .compact();                                                            // "xxx.yyy.zzz" 문자열로 완성
    }

    // 토큰에서 이메일 꺼내기
    public String getEmail(String token) {
        return getClaims(token).getSubject(); // payload의 subject(이메일) 반환
    }

    // 토큰 유효성한지를 검사(true/false)
    public boolean isValid(String token) {
        try {
            getClaims(token); // 파싱 시도 (실패하면 예외 발생)
            return true;      // 예외 없음 → 유효
        } catch (JwtException | IllegalArgumentException e) { // 만료·위조·형식 오류·빈 값
            return false;     // 예외 발생 → 무효
        }
    }

    // 토큰 검증 후 payload(Claims) 꺼내기 - 내부 공통 메서드
    private Claims getClaims(String token) {
        return Jwts.parser()              // 파서 빌더 시작
                .verifyWith(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8))) // 같은 시크릿 키로 검증 설정
                .build()                  // 파서 완성
                .parseSignedClaims(token) // 서명·만료 확인 (실패 시 예외)
                .getPayload();            // 통과하면 payload 반환
    }
}
