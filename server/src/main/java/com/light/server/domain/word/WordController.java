package com.light.server.domain.word;

import com.light.server.domain.word.dto.SaveWordRequest;
import com.light.server.domain.word.dto.WordResponse;
import com.light.server.global.apiPayload.CustomResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@Tag(name = "단어장", description = "사용자 단어장 관리 API")
@RestController
@RequestMapping("/api/words")
@RequiredArgsConstructor
public class WordController {

    private final WordService wordService;

    @Operation(summary = "단어 저장", description = "추출된 용어를 사용자의 단어장에 저장함.")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "저장 성공"),
            @ApiResponse(responseCode = "401", description = "인증 실패"),
            @ApiResponse(responseCode = "404", description = "존재하지 않는 용어 ID"),
            @ApiResponse(responseCode = "409", description = "이미 저장된 용어")
    })
    @PostMapping
    public ResponseEntity<CustomResponse<WordResponse>> saveWord(
            @Validated @RequestBody SaveWordRequest request,
            Principal principal) {
        WordResponse response = wordService.saveWord(principal.getName(), request.termId());
        return ResponseEntity.status(HttpStatus.CREATED).body(CustomResponse.onSuccess(HttpStatus.CREATED, response));
    }

    @Operation(summary = "단어장 목록 조회", description = "사용자의 단어장에 저장된 용어 목록을 최신순으로 반환함.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "조회 성공"),
            @ApiResponse(responseCode = "401", description = "인증 실패")
    })
    @GetMapping
    public ResponseEntity<CustomResponse<List<WordResponse>>> getWords(Principal principal) {
        return ResponseEntity.ok(CustomResponse.onSuccess(wordService.getWords(principal.getName())));
    }

    @Operation(summary = "단어 삭제", description = "단어장에서 특정 용어를 삭제함.")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "삭제 성공"),
            @ApiResponse(responseCode = "401", description = "인증 실패"),
            @ApiResponse(responseCode = "403", description = "본인 단어장이 아님"),
            @ApiResponse(responseCode = "404", description = "존재하지 않는 단어")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWord(
            @Parameter(description = "삭제할 단어장 항목 ID") @PathVariable Long id,
            Principal principal) {
        wordService.deleteWord(principal.getName(), id);
        return ResponseEntity.noContent().build();
    }
}
