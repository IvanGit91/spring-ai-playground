package org.personal.me.springaiplayground.controller;

import org.personal.me.springaiplayground.service.LlmService;
import org.personal.me.springaiplayground.service.OpenAiService;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final OpenAiService openAiService;
    private final LlmService llmService;

    public AiController(OpenAiService openAiService, LlmService llmService) {
        this.openAiService = openAiService;
        this.llmService = llmService;
    }

    @PostMapping("/chatOpenAI")
    public ResponseEntity<String> chatOpenAI(@RequestBody Map<String, String> body) {
        String prompt = body.get("prompt");
        String response = openAiService.generateResponse(prompt);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/chat")
    public Mono<String> chatOllama(@RequestBody Map<String, String> body) {
        String prompt = body.get("prompt");
        return llmService.generateText(prompt);
    }

    @PostMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> stream(@RequestBody Map<String, String> body) {
        String prompt = body.get("prompt");
        return llmService.streamResponse(prompt);
    }
}
