// 모든 HTTP 요청을 가로채 JWT 토큰을 검증하고 Spring Security에 인증 정보를 등록하는 필터
package com.light.server.global.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    // OncePerRequestFilter: 요청당 정확히 한 번만 실행되는 필터 (리다이렉트 등 중복 실행 방지)

    private final JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {

        String token = extractToken(request); // Authorization 헤더에서 토큰 추출

        // 토큰이 존재하고 유효한 경우에만 인증 처리
        if (token != null && jwtUtil.isValid(token)) {
            String email = jwtUtil.getEmail(token); // 토큰 payload에서 이메일 추출

            // Spring Security 인증 객체 생성
            // 세 번째 인자(권한 목록)는 현재 역할 없이 빈 리스트로 설정
            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(email, null, List.of());

            // SecurityContext에 인증 정보 등록
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }

        filterChain.doFilter(request, response); // 다음 필터 또는 컨트롤러로 요청 전달
    }

    // Authorization 헤더에서 "Bearer <token>" 형태의 토큰을 추출하는 메서드
    private String extractToken(HttpServletRequest request) {
        String header = request.getHeader("Authorization");

        // 헤더가 없거나 "Bearer "로 시작하지 않으면 토큰 없음으로 처리
        if (header == null || !header.startsWith("Bearer ")) {
            return null;
        }

        return header.substring(7); // "Bearer " 7글자를 제거하고 순수 토큰만 반환
    }
}
