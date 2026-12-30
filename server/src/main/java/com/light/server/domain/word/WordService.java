package com.light.server.domain.word;

import com.light.server.domain.term.Term;
import com.light.server.domain.term.TermRepository;
import com.light.server.domain.user.User;
import com.light.server.domain.user.UserRepository;
import com.light.server.domain.word.dto.WordResponse;
import com.light.server.global.exception.AppException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class WordService {

    private final WordRepository wordRepository;
    private final UserRepository userRepository;
    private final TermRepository termRepository;

    // 단어장에 용어 추가
    @Transactional
    public WordResponse saveWord(String email, Long termId) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "사용자를 찾을 수 없습니다."));
        Term term = termRepository.findById(termId)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "존재하지 않는 용어입니다."));

        try {
            Word word = wordRepository.save(new Word(user, term));
            return WordResponse.from(word);
        } catch (DataIntegrityViolationException e) {
            // users 테이블의 unique(user_id, term_id) 제약 조건 위반 → 이미 저장된 용어
            throw new AppException(HttpStatus.CONFLICT, "이미 단어장에 저장된 용어입니다.");
        }
    }

    // 사용자 단어장 목록 조회 (최신순)
    public List<WordResponse> getWords(String email) {
        return wordRepository.findAllByUser_EmailOrderByCreatedAtDesc(email)
                .stream()
                .map(WordResponse::from)
                .toList();
    }

    // 단어장에서 용어 삭제 — 본인 소유 여부 확인 후 삭제
    @Transactional
    public void deleteWord(String email, Long wordId) {
        Word word = wordRepository.findByIdAndUser_Email(wordId, email)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "단어장 항목을 찾을 수 없습니다."));
        wordRepository.delete(word);
    }
}
