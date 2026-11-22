package com.light.server.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity                                            // JPA가 이 클래스를 DB 테이블과 매핑
@Table(name = "users")                             // 매핑할 테이블명
@Getter                                            // 모든 필드의 getter 자동 생성
@NoArgsConstructor(access = AccessLevel.PROTECTED) // JPA용 기본 생성자, 외부 직접 생성 방지

public class User {

    @Id                                                 // PK
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true) // NOT NULL, UNIQUE
    private String email;

    @Column(nullable = false)               // NOT NULL
    private String password;               // BCrypt 암호화 저장

    public User(String email, String password) {
        this.email = email;
        this.password = password;
    }
}
