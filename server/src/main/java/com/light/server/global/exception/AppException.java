// HTTP 상태코드와 메시지를 함께 담는 커스텀 예외 클래스
package com.light.server.global.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class AppException extends RuntimeException {

    private final HttpStatus status; // 반환할 HTTP 상태코드

    public AppException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }
}
