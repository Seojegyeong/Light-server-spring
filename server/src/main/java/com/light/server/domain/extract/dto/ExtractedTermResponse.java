package com.light.server.domain.extract.dto;

import com.light.server.domain.term.Term;

import java.util.List;

public record ExtractedTermResponse(
        Long id,
        String name,
        String category,
        String description,
        String example,
        List<String> aliases
) {
    public static ExtractedTermResponse from(Term term) {
        return new ExtractedTermResponse(
                term.getId(),
                term.getName(),
                term.getCategory(),
                term.getDescription(),
                term.getExample(),
                term.getAliases()
        );
    }
}
