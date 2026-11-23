package com.light.server.domain.word;

import com.light.server.domain.user.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "words")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Word {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user; // N:1

    @Column(nullable = false)
    private String word;

    @Column(nullable = false)
    private String meaning;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    public Word(User user, String word, String meaning) {
        this.user = user;
        this.word = word;
        this.meaning = meaning;
    }
}
