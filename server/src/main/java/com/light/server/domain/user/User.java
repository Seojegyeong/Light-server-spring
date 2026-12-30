// users 테이블과 매핑되는 유저 엔티티
package com.light.server.domain.user;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password; // BCrypt 암호화 저장

    @Column(name = "anthropic_api_key")
    private String anthropicApiKey; // 사용자가 직접 발급받은 Anthropic API 키

    public User(String email, String password) {
        this.email = email;
        this.password = password;
    }

    public void updateAnthropicApiKey(String anthropicApiKey) {
        this.anthropicApiKey = anthropicApiKey;
    }
}
