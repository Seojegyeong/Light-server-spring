package com.light.server.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity                                            // JPA가 이 클래스를 DB 테이블과 매핑
@Table(name = "words")                             // 매핑할 테이블명
@Getter                                            // 모든 필드의 getter 자동 생성
@NoArgsConstructor(access = AccessLevel.PROTECTED)

public class Word {

    @Id                                                 // PK
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false) // N:1, User는 실제 사용 시점에 조회
    @JoinColumn(name = "user_id")                        // FK 컬럼명 지정
    private User user;

    @Column(nullable = false) // NOT NULL
    private String word;

    @Column(nullable = false) // NOT NULL
    private String meaning;

    @CreationTimestamp                // INSERT 시점의 시간 자동 저장
    @Column(updatable = false)        // 이후 UPDATE 불가
    private LocalDateTime createdAt;  // DB 컬럼명 → created_at

    public Word(User user, String word, String meaning) {
        this.user = user;
        this.word = word;
        this.meaning = meaning;
    }
}
