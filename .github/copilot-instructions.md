# GitHub Copilot 코드 리뷰 공통 지침

## 리뷰 언어

모든 리뷰 코멘트는 **한국어**로 작성한다.

## 리뷰 대상

이 저장소는 Spring Boot 기반 백엔드 서버다.
- Java 21, Spring Boot 4.x
- Spring Data JPA, Spring Security, PostgreSQL
- Lombok, Jakarta Validation

## 리뷰 방침

백엔드 입문자를 위한 리뷰이므로, 문제를 발견했을 때 왜 문제가 되는지 이유와 관련 개념을 함께 설명한다.

단순한 스타일 지적보다 **실질적인 버그, 보안 취약점, 잘못된 설계**를 우선 리뷰한다.

## 공통 규칙

### 민감 정보 하드코딩 (application*.yml / *.properties)

`application*.yml` 또는 `*.properties`에 실제 비밀번호, API 키, JWT 시크릿이 직접 작성된 경우 지적한다.
환경 변수 참조(`${DB_PASSWORD}`)를 사용해야 한다.

### 테스트

PR에서 Service 로직이 변경됐는데 테스트 변경이 없으면 지적한다.
