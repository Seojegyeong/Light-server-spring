package com.light.server.domain.word;

import com.light.server.domain.word.dto.SaveWordRequest;
import com.light.server.domain.word.dto.WordResponse;
import com.light.server.global.apiPayload.CustomResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/words")
@RequiredArgsConstructor
public class WordController {

    private final WordService wordService;

    // POST /api/words — 단어장에 용어 저장 (JWT 인증 필요)
    @PostMapping
    public ResponseEntity<CustomResponse<WordResponse>> saveWord(
            @Validated @RequestBody SaveWordRequest request,
            Principal principal) {
        WordResponse response = wordService.saveWord(principal.getName(), request.termId());
        return ResponseEntity.status(HttpStatus.CREATED).body(CustomResponse.onSuccess(HttpStatus.CREATED, response));
    }

    // GET /api/words — 사용자 단어장 목록 조회 (JWT 인증 필요)
    @GetMapping
    public ResponseEntity<CustomResponse<List<WordResponse>>> getWords(Principal principal) {
        return ResponseEntity.ok(CustomResponse.onSuccess(wordService.getWords(principal.getName())));
    }

    // DELETE /api/words/{id} — 단어장에서 용어 삭제 (JWT 인증 필요)
    @DeleteMapping("/{id}")
    public ResponseEntity<CustomResponse<Void>> deleteWord(
            @PathVariable Long id,
            Principal principal) {
        wordService.deleteWord(principal.getName(), id);
        return ResponseEntity.ok(CustomResponse.onSuccess(null));
    }
}
