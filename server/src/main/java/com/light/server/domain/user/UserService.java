package com.light.server.domain.user;

import com.light.server.global.exception.AppException;
import com.light.server.global.util.AesEncryptionUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final AesEncryptionUtil aesEncryptionUtil;

    // 사용자의 Anthropic API 키를 AES 암호화 후 저장
    @Transactional
    public void setAnthropicApiKey(String email, String apiKey) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "사용자를 찾을 수 없습니다."));
        user.updateAnthropicApiKey(aesEncryptionUtil.encrypt(apiKey));
    }

    // DB에서 암호화된 키를 꺼내 복호화 후 반환 — 미등록 시 422 예외 발생
    @Transactional(readOnly = true)
    public String getAnthropicApiKey(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "사용자를 찾을 수 없습니다."));
        if (user.getAnthropicApiKey() == null) {
            throw new AppException(HttpStatus.UNPROCESSABLE_CONTENT, "Anthropic API 키를 먼저 등록해주세요.");
        }
        return aesEncryptionUtil.decrypt(user.getAnthropicApiKey());
    }
}
