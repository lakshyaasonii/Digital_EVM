package com.example.digital_evm.Service;

import com.example.digital_evm.DTO.GeminiRequest;
import com.example.digital_evm.DTO.GeminiResponse;
import io.swagger.v3.oas.models.PathItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GeminiService {
    @Autowired
    private RestTemplate restTemplate;

    @Value("${gemini.api.url}")
    private String apiUrl;

    @Value("${gemini.api.model}")
    private String model;

    @Value("${gemini.api.key}")
    private String apiKey;

    public GeminiResponse askGemini(String msg){
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", String.valueOf(MediaType.APPLICATION_JSON));
        headers.set("x-goog-api-key", apiKey);

        GeminiRequest body = new GeminiRequest();
        body.setModel(model);
        body.setInput(msg);
        HttpEntity<GeminiRequest> entity = new HttpEntity<>(body,headers);
        GeminiResponse response = restTemplate.postForObject(apiUrl,entity, GeminiResponse.class);
        if(response == null){
            throw new IllegalStateException("Gemini API sends Null response!!");
        }
        return response;
    }
}
