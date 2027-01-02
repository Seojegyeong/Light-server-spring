<img width="1280" height=auto alt="main_1" src="https://github.com/user-attachments/assets/b716c4e9-2c1e-4926-a1b7-612f279ce9bd" />

# light-server-spring

light-server Node.js + Express → Spring Boot 마이그레이션

경제 뉴스 기사를 붙여넣으면 AI가 금융 용어를 골라 설명해주는 크롬 확장 프로그램 **light**의 백엔드 API 서버입니다.

<br>

## 📌 프로젝트 소개

개인 투자자나 경제 뉴스 입문자는 기사에 등장하는 금융 용어를 일일이 검색하며 읽어야 합니다.

light-server-spring은 이 불편을 해결하기 위해 만든 AI 기반 금융 용어 추출 서비스입니다.

- 기사 본문을 붙여넣으면 Claude AI가 금융 용어를 자동으로 선별합니다
- 내부 용어 사전을 우선 조회해 불필요한 AI 호출을 최소화합니다
- 사전에 없는 용어는 Claude AI가 정의·예시 문장을 실시간으로 생성하고 DB에 저장합니다
- 추출된 용어를 개인 단어장에 저장하고 관리할 수 있습니다

개인 프로젝트로, 로컬 환경에서 검증했습니다.

<br>

## 🛠 기술 스택

| 분류 | 기술 |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 4.2.0 |
| ORM | Spring Data JPA + Hibernate |
| Security | Spring Security 7 + JWT |
| DB | MySQL 9 + Flyway |
| AI | Claude API (Anthropic Java SDK 2.34.0) |
| Docs | springdoc-openapi 3.0.0 (Swagger UI) |
| 기타 | Lombok |

<br>

## 🔑 API 명세

| Method | Endpoint | 설명 | 인증 |
|---|---|---|---|
| POST | `/api/auth/signup` | 회원가입 | 불필요 |
| POST | `/api/auth/login` | 로그인 (JWT 발급) | 불필요 |
| PUT | `/api/users/me/api-key` | Anthropic API 키 등록 | 필요 |
| POST | `/api/extract` | 기사에서 금융 용어 추출 | 필요 |
| POST | `/api/words` | 단어장에 용어 저장 | 필요 |
| GET | `/api/words` | 단어장 목록 조회 | 필요 |
| DELETE | `/api/words/{id}` | 단어장 항목 삭제 | 필요 |

> 로컬 실행 후 Swagger UI: `http://localhost:8080/swagger-ui/index.html`

<br>

## 🚀 로컬 실행 방법

**사전 요구사항**
- Java 21
- MySQL 9

**1. 저장소 클론**
```bash
git clone https://github.com/Seojegyeong/light-server-spring.git
cd light-server-spring/server
```

**2. 환경 변수 설정**
```bash
cp .env.example .env
# .env 파일에 값 입력
```

**3. 애플리케이션 실행**
```bash
./gradlew bootRun
```

<br>

## 🔎 주요 기술적 도전과 해결

**1. 사용자별 Anthropic API 키 관리**

서버 공용 키 대신 사용자가 본인의 API 키를 등록해 사용하는 구조를 택했습니다.
DB에 평문으로 저장하면 유출 위험이 있어 AES-256-CBC 방식으로 암호화하고, 복호화에 필요한 IV를 암호문 앞에 붙여 함께 저장합니다.
요청마다 복호화한 키로 Anthropic 클라이언트를 생성합니다.

**2. 용어 추출 2단계 파이프라인**

기사 한 편에서 모든 용어 설명을 한 번에 생성하면 토큰 비용이 크고 응답 파싱이 불안정합니다.
1단계에서 용어 이름 목록만 추출하고, 2단계에서 용어별로 DB 조회 → 없으면 설명 생성 순으로 처리해 불필요한 AI 호출을 줄였습니다.

**3. 동시 요청 시 용어 중복 저장 방지**

같은 용어가 동시에 요청되면 AI 생성 후 INSERT가 두 번 일어나 중복 저장될 수 있습니다.
`saveAndFlush()`로 즉시 flush해 unique 제약 위반을 트랜잭션 내부에서 잡고, `DataIntegrityViolationException` 발생 시 기존 항목을 조회해 반환하도록 처리했습니다.

**4. Swagger 의존성 충돌 해결**

Anthropic SDK가 `swagger-annotations:2.2.31`을 내부에 포함하고 있어, springdoc이 사용하는 `swagger-annotations-jakarta:2.2.38`의 `$dynamicRef()` 메서드를 찾지 못해 `/v3/api-docs` 접근 시 500 에러가 발생했습니다.
`build.gradle`에서 Anthropic SDK의 구버전 swagger-annotations를 `exclude` 처리해 해결했습니다.

<br>

## 📁 프로젝트 구조

```
server/
└── src/main/java/com/light/server/
    ├── domain/
    │   ├── auth/          # 회원가입, 로그인
    │   ├── user/          # Anthropic API 키 등록
    │   ├── extract/       # Claude AI 금융 용어 추출
    │   ├── word/          # 단어장 저장/조회/삭제
    │   └── term/          # 용어 사전 (DB)
    └── global/
        ├── config/        # Security, Swagger 설정
        ├── jwt/           # JWT 필터, 유틸
        ├── exception/     # 전역 예외 처리
        ├── security/      # 인증/인가 핸들러
        ├── util/          # AES 암호화 유틸
        └── apiPayload/    # 공통 응답 포맷
```

<br>

## 🙋 개발자

| 이름 | 역할 | GitHub |
|---|---|---|
| 서제경 | Backend / AI | [@Seojegyeong](https://github.com/Seojegyeong) |

<br>

<div align="center">

<img width="100" height=auto alt="logo" src="https://github.com/user-attachments/assets/77ca518b-231b-43e4-96cd-0e1fde0ab9ef" />

<sub>© 2026 light. All rights reserved.</sub>

</div>
