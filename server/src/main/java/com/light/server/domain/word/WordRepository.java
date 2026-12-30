package com.light.server.domain.word;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WordRepository extends JpaRepository<Word, Long> {

    // 사용자의 단어장 목록 조회 (최신순)
    List<Word> findAllByUser_EmailOrderByCreatedAtDesc(String email);

    // 단어 소유자 확인용 (삭제 시 본인 소유 여부 검증)
    Optional<Word> findByIdAndUser_Email(Long id, String email);
}
