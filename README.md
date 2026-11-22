# light-server-spring

light-server Node.js + Express → Spring Boot 마이그레이션

<br>

## ✨ About

light-server-spring은 light 크롬 확장 프로그램의 백엔드 API 서버입니다.

경제 뉴스 기사 본문을 받아 AI로 금융 용어를 추출하고, 정의와 예시 문장을 반환합니다.
내부 용어 사전을 우선 조회해 불필요한 API 호출을 최소화하고,
사전에 없는 용어는 Claude AI가 실시간으로 설명을 생성합니다.

<br>

## 🛠 Tech Stack

- Java 21
- Spring Boot 4.2.0
- Spring Data JPA
- Spring Security
- PostgreSQL
- Lombok

<br>

## 📁 Project Structure

```
server/
├── build.gradle
└── src/
    └── main/
        ├── java/com/light/server/
        │   └── ServerApplication.java
        └── resources/
            └── application.yml
```
