package com.light.server.global.config;

import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

// Anthropic(Claude) API 클라이언트를 Spring Bean으로 등록하는 설정 클래스
@Configuration
public class AnthropicConfig {

    // .env의 ANTHROPIC_API_KEY 값을 주입받아 클라이언트 인증에 사용
    @Value("${anthropic.api.key}")
    private String apiKey;

    // HTTP 기반 Anthropic 클라이언트 생성 — ClaudeExtractService에서 주입받아 사용
    @Bean
    public AnthropicClient anthropicClient() {
        return AnthropicOkHttpClient.builder()
                .apiKey(apiKey)
                .build();
    }
}
