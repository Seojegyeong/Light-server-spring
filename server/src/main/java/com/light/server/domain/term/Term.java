package com.light.server.domain.term;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "terms")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Term {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    private String category;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(columnDefinition = "TEXT")
    private String example;

    @ElementCollection
    @CollectionTable(name = "term_aliases", joinColumns = @JoinColumn(name = "term_id"))
    @Column(name = "alias")
    private List<String> aliases = new ArrayList<>();

    public Term(String name, String category, String description, String example, List<String> aliases) {
        this.name = name;
        this.category = category;
        this.description = description;
        this.example = example;
        this.aliases = aliases != null ? aliases : new ArrayList<>();
    }
}
