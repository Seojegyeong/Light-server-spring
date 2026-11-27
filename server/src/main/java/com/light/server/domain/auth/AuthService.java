// 회원가입·로그인 비즈니스 로직을 담당하는 서비스 클래스
package com.light.server.domain.auth;

import com.light.server.domain.auth.dto.LoginRequest;
import com.light.server.domain.auth.dto.LoginResponse;
import com.light.server.domain.auth.dto.SignupRequest;
import com.light.server.domain.user.User;
import com.light.server.domain.user.UserRepository;
import com.light.server.global.exception.AppException;
import com.light.server.global.jwt.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service                        // Spring이 이 클래스를 Bean으로 등록해 다른 곳에서 주입 가능하게 함
@RequiredArgsConstructor        // final 필드를 받는 생성자를 자동 생성해 Spring이 의존성을 주입
@Transactional(readOnly = true) // 모든 메서드에 읽기 전용 트랜잭션 기본 적용 (불필요한 쓰기 감지 비활성화)

public class AuthService {

    // 로그인 실패 시 이메일·비밀번호 오류 메시지를 동일하게 반환
    // → "이메일이 없다"고 알리면 공격자가 계정 존재 여부를 알 수 있기 때문
    private static final String LOGIN_FAIL_MESSAGE = "이메일 또는 비밀번호가 올바르지 않습니다.";

    private final UserRepository userRepository;   // DB에서 유저 조회·저장
    private final PasswordEncoder passwordEncoder; // SecurityConfig에 등록한 BCrypt 암호화 Bean
    private final JwtUtil jwtUtil;                 // JWT 토큰 생성

    @Transactional // 읽기 전용 기본값을 오버라이드 → DB에 실제로 저장하는 쓰기 트랜잭션 적용
    public void signup(SignupRequest request) {

        // 같은 이메일로 이미 가입된 유저가 있으면 예외 발생 → 회원가입 중단
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new AppException(HttpStatus.CONFLICT, "이미 사용 중인 이메일입니다.");
        }

        // 이메일과 BCrypt로 암호화한 비밀번호로 User 객체 생성
        // → 평문 비밀번호는 절대 DB에 저장하지 않음
        User user = new User(
                request.getEmail(),
                passwordEncoder.encode(request.getPassword())
        );

        // User 객체를 DB에 저장 → JPA가 INSERT 쿼리 자동 실행
        // INSERT INTO users (email, password) VALUES (?, ?)
        userRepository.save(user);
    }

    public LoginResponse login(LoginRequest request) {

        // 이메일로 유저 조회
        // → 없으면 orElseThrow()가 예외 발생 (계정 존재 여부를 숨기기 위해 공통 메시지 사용)
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new AppException(HttpStatus.UNAUTHORIZED, LOGIN_FAIL_MESSAGE));

        // 입력한 평문 비밀번호와 DB에 저장된 BCrypt 암호화 비밀번호 비교
        // passwordEncoder.matches(평문, 암호화된값) → 일치하면 true, 아니면 false
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new AppException(HttpStatus.UNAUTHORIZED, LOGIN_FAIL_MESSAGE);
        }

        // 비밀번호 검증 통과 → 이메일을 담은 JWT 토큰 생성
        String token = jwtUtil.generateToken(user.getEmail());

        // 토큰을 LoginResponse에 담아 반환 → Controller가 클라이언트에게 전달
        return new LoginResponse(token);
    }
}
