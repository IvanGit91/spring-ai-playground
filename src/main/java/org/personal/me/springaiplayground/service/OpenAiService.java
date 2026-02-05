package org.personal.me.springaiplayground.service;

import org.personal.me.springaiplayground.payload.request.OpenAiRequest;
import org.personal.me.springaiplayground.payload.response.OpenAiResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Objects;

@Service
public class OpenAiService {

    private final RestTemplate restTemplate = new RestTemplate();
    @Value("${openai.api-key}")
    private String apiKey;
    @Value("${openai.model}")
    private String model;

    public String generateResponse(String userPrompt) {
        String url = "https://api.openai.com/v1/chat/completions";

        OpenAiRequest.Message userMessage = new OpenAiRequest.Message();
        userMessage.setRole("user");
        userMessage.setContent(userPrompt);

        OpenAiRequest request = new OpenAiRequest();
        request.setModel(model);
        request.setMessages(List.of(userMessage));

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        HttpEntity<OpenAiRequest> entity = new HttpEntity<>(request, headers);

        ResponseEntity<OpenAiResponse> response = restTemplate.exchange(
                url,
                HttpMethod.POST,
                entity,
                OpenAiResponse.class
        );

        return Objects.requireNonNull(response.getBody()).getChoices().getFirst().getMessage().getContent();
    }
}
