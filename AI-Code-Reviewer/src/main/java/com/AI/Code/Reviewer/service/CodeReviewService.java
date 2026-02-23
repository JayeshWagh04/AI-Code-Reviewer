package com.AI.Code.Reviewer.service;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.HashMap;
import java.util.Map;

@Service
public class CodeReviewService {

    @Value("${ollama.api.url}")
    private String apiUrl;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public String reviewCode(String code) {

        try {

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", "llama3");
            requestBody.put("prompt",
                    "Review the following Java code and suggest improvements:\n" + code);
            requestBody.put("stream", false);

            HttpEntity<Map<String, Object>> entity =
                    new HttpEntity<>(requestBody, headers);

            ResponseEntity<String> response =
                    restTemplate.postForEntity(apiUrl, entity, String.class);

            // Convert JSON string to object
            JsonNode root = objectMapper.readTree(response.getBody());

            // Extract only AI response text
            return root.get("response").asText();

        } catch (Exception e) {
            return "Error occurred: " + e.getMessage();
        }
    }
}