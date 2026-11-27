// 애플리케이션 전역 예외를 처리해 클라이언트에게 적절한 HTTP 응답을 반환하는 핸들러
package com.light.server.global.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice // 모든 컨트롤러에서 발생하는 예외를 여기서 가로채 처리
public class GlobalExceptionHandler {

    // AppException 처리 → 예외에 담긴 status·message 그대로 반환
    // ex) 409 "이미 사용 중인 이메일입니다.", 401 "이메일 또는 비밀번호가 올바르지 않습니다."
    @ExceptionHandler(AppException.class)
    public ResponseEntity<Map<String, String>> handleAppException(AppException e) {
        return ResponseEntity.status(e.getStatus())
                .body(Map.of("message", e.getMessage()));
    }

    // 동시 회원가입 경쟁 조건에서 DB unique 제약 위반 시 409로 매핑
    // existsByEmail 체크와 save() 사이에 끼어든 요청이 DataIntegrityViolationException을 던질 수 있음
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> handleDataIntegrityViolation(DataIntegrityViolationException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("message", "이미 사용 중인 이메일입니다."));
    }

    // @Validated 검증 실패 처리 → 400 Bad Request + 필드별 오류 메시지 반환
    // ex) { "email": "must not be blank", "password": "size must be between 8 and ..." }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationException(MethodArgumentNotValidException e) {
        Map<String, String> errors = new HashMap<>();

        // 검증에 실패한 필드와 오류 메시지를 맵에 담음
        for (FieldError error : e.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }

        return ResponseEntity.badRequest().body(errors);
    }
}
