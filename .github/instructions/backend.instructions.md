---
applyTo: "server/src/**/*.java"
---

# 백엔드 코드 리뷰 규칙

## 보안

### 하드코딩 금지
비밀번호, API 키, DB 접속 정보, JWT 시크릿 등 민감 정보가 Java 소스에 직접 작성된 경우 지적한다.
`@Value("${jwt.secret}")` 또는 환경 변수 참조로 대체해야 한다.

### SQL Injection
`EntityManager.createQuery` / `createNativeQuery`, `JdbcTemplate.query` 등에서 문자열 연결(`+`)로 쿼리를 조합하면 지적한다.
파라미터 바인딩(`:param`, `?`)을 사용해야 한다.

나쁜 예:
```java
em.createQuery("SELECT u FROM User u WHERE u.email = '" + email + "'");
jdbcTemplate.query("SELECT * FROM users WHERE email = '" + email + "'", mapper);
```

좋은 예:
```java
em.createQuery("SELECT u FROM User u WHERE u.email = :email", User.class)
  .setParameter("email", email);
```

### 인증·인가 누락
`SecurityConfig`에서 모든 요청이 `.permitAll()`이거나 새로운 엔드포인트가 인증 없이 열려 있으면 지적한다.

현재 사용자 검증 없이 다른 사용자의 리소스에 접근 가능한 경우(IDOR)를 지적한다.

### 민감 정보 로깅
비밀번호, 토큰, 개인정보가 `log.info()` 등으로 출력되면 지적한다.

---

## 예외 처리

### 예외 무시 금지
빈 `catch` 블록이나 단순 `e.printStackTrace()`는 지적한다.
예외는 로거로 기록하거나 커스텀 예외로 감싸서 상위로 전파해야 한다.

### 일관된 에러 응답
Controller에서 예외를 직접 처리하며 각기 다른 응답 형식을 반환하면 `@RestControllerAdvice`를 사용한 전역 예외 처리를 권장한다.

### HTTP 상태 코드
잘못된 HTTP 상태 코드 사용을 지적한다.

| 상황 | 올바른 코드 |
|------|------------|
| 생성 성공 | `201 Created` |
| 삭제 성공 | `204 No Content` |
| 유효성 검사 실패 | `400 Bad Request` |
| 인증 없음 | `401 Unauthorized` |
| 권한 없음 | `403 Forbidden` |
| 리소스 없음 | `404 Not Found` |
| 중복 데이터 | `409 Conflict` |

비즈니스 로직 오류를 `500 Internal Server Error`로 반환하면 지적한다. 상황에 맞는 4xx 코드를 사용해야 한다.

---

## API 설계

### REST 네이밍
URL에 동사 사용을 지적한다. 리소스는 명사로 표현한다.
- 나쁜 예: `POST /api/createUser`, `GET /api/getWords`
- 좋은 예: `POST /api/users`, `GET /api/words`

### 응답 구조 일관성
Entity를 Response Body로 직접 반환하면 지적한다. 별도 DTO를 사용해 필요한 필드만 노출해야 한다.

### @Valid 누락
검증 제약조건이 있는 입력 DTO를 `@RequestBody`로 받는 Controller 파라미터에 `@Valid`(또는 컨트롤러 수준의 `@Validated`)가 없으면 지적한다.

---

## Lombok — Entity 적용 규칙

- Entity에 `@Setter`를 사용하면 지적한다. 상태 변경은 `changeNickname()`처럼 의미가 드러나는 메서드로 한다.
- Entity의 기본 생성자는 `@NoArgsConstructor(access = AccessLevel.PROTECTED)`로 외부 직접 생성을 막아야 한다.
- `@Data`는 Entity에 사용하지 않는다. 연관관계가 있으면 `toString` / `equals` / `hashCode`에서 무한 순환이나 의도치 않은 지연 로딩이 발생한다. `@Getter`와 필요한 어노테이션만 개별 적용한다.
- `@AllArgsConstructor`를 public으로 Entity에 노출하지 않는다.

---

## JPA · 트랜잭션

### N+1 문제
`@ManyToOne` / `@OneToOne`은 기본값이 `FetchType.EAGER`다. `fetch = FetchType.LAZY`를 명시하지 않으면 지적한다.

반복문 안에서 연관 엔티티에 접근하는 패턴이 보이면 N+1 문제 가능성을 안내한다. `fetch join` 또는 `@EntityGraph` 사용을 제안한다.

### 트랜잭션
데이터를 변경하는 Service 메서드에 `@Transactional`이 없으면 지적한다. 클래스 레벨에 선언된 `@Transactional`도 고려한다.

조회 전용 Service 메서드에는 `@Transactional(readOnly = true)` 사용을 권장한다.

### Optional 직접 접근
`Optional.get()`을 바로 사용하면 `NoSuchElementException` 위험이 있다. `orElseThrow()`로 의미 있는 예외를 던지도록 안내한다.
