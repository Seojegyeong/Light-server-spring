package com.light.server.domain.word;

import com.light.server.domain.term.Term;
import com.light.server.domain.user.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "words", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"user_id", "term_id"})
})
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Word {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id")
    private User user;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "term_id")
    private Term term;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    public Word(User user, Term term) {
        this.user = user;
        this.term = term;
    }
}
