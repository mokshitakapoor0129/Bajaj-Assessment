package com.mokshita.bfhl;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.Map;
import java.util.List;

@Service
public class AIService {

    private final WebClient webClient = WebClient.create();
    private final String API_KEY = "AIzaSyDcCLXF28U9ifHrMZaEdSdngMZub-GeAbQ";

    public String askAI(String question) {

        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-1.5-flash:generateContent?key=" + API_KEY;

        Map<String, Object> requestBody = Map.of(
                "contents", List.of(
                        Map.of("parts", List.of(
                                Map.of("text", question)
                        ))
                )
        );

        try {
            Map response = webClient.post()
                    .uri(url)
                    .bodyValue(requestBody)
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            List<Map> candidates = (List<Map>) response.get("candidates");
            Map content = (Map) candidates.get(0).get("content");
            List<Map> parts = (List<Map>) content.get("parts");

            return parts.get(0).get("text").toString().trim();

        } catch (Exception e) {
            e.printStackTrace();  // Important for debugging
            return "AI Error";
        }
    }
}
