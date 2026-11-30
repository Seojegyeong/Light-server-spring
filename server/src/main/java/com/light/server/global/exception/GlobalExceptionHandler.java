// 애플리케이션 전역 예외를 처리해 클라이언트에게 적절한 HTTP 응답을 반환하는 핸들러
package com.light.server.global.exception;

import com.light.server.global.apiPayload.CustomResponse;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

// 모든 컨트롤러에서 발생하는 예외를 가로채 CustomResponse 포맷으로 통일해서 반환
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 서비스 레이어에서 개발자가 직접 던지는 예외
    // AppException - HttpStatus와 message를 함께 담고 있어서 그대로 꺼내 씀
    @ExceptionHandler(AppException.class)
    public ResponseEntity<CustomResponse<Void>> handleAppException(AppException e) {
        String code = String.valueOf(e.getStatus().value());
        return ResponseEntity.status(e.getStatus())
                .body(CustomResponse.onFailure(code, e.getMessage()));
    }

    // Spring이 자동으로 던지는 예외 - 프레임워크가 특정 상황에서 알아서 던짐
    /* Spring이 기본 에러 포맷으로 응답하기 때문에 GlobalExceptionHandler에서 가로채서 CustomResponse 포맷으로 바꿔줌 */

    // 동시 회원가입 경쟁 조건에서 DB unique 제약 위반 시 409로 매핑
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<CustomResponse<Void>> handleDataIntegrityViolation(DataIntegrityViolationException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(CustomResponse.onFailure(String.valueOf(HttpStatus.CONFLICT.value()), "이미 사용 중인 이메일입니다."));
    }

    // @Valid 붙은 요청 바디 검증 실패 처리 → 400 Bad Request
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<CustomResponse<Void>> handleValidationException(MethodArgumentNotValidException e) {
        String message = e.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining(" / "));

        return ResponseEntity.badRequest()
                .body(CustomResponse.onFailure(String.valueOf(HttpStatus.BAD_REQUEST.value()), message));
    }
}
