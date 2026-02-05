package org.personal.me.springaiplayground.service;

import org.personal.me.springaiplayground.dto.OllamaStreamChunk;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;
import java.util.Objects;

@Service
public class LlmService {

    private final WebClient webClient;

    @Value("${ollama.model}")
    private String model;

    public LlmService(WebClient.Builder builder,
                      @Value("${ollama.url}") String url) {
        this.webClient = builder.baseUrl(url).build();
    }

    public Mono<String> generateText(String prompt) {
        Map<String, Object> requestBody = Map.of(
                "model", model,
                "prompt", prompt,
                "stream", false
        );

        return webClient.post()
                .uri("/api/generate")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(Map.class)
                .map(response -> (String) response.get("response"));
    }

    public Flux<String> streamResponse(String prompt) {
        Map<String, Object> requestBody = Map.of(
                "model", model,
                "prompt", prompt,
                "stream", true
        );

        return webClient.post()
                .uri("/api/generate")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(requestBody)
                .retrieve()
                .bodyToFlux(OllamaStreamChunk.class)
                .takeUntil(OllamaStreamChunk::done)
                .map(OllamaStreamChunk::response)
                .filter(Objects::nonNull);
    }
}
