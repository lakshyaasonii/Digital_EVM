package com.example.digital_evm.Controller;

import com.example.digital_evm.DTO.GeminiRequest;
import com.example.digital_evm.DTO.GeminiResponse;
import com.example.digital_evm.Service.GeminiService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/gemini")
@Tag(name = "Gemini API key", description = "Ask any doubt with Gemini")
public class GeminiController {
    @Autowired
    private GeminiService geminiService;

    @PostMapping("/ask")
    public ResponseEntity<?> ask(@RequestBody GeminiRequest request){
        GeminiResponse response = geminiService.askGemini(request.getInput());
        String reply = response.getSteps().get(1).getContent().get(0).getText();
        return new ResponseEntity<>(reply,HttpStatus.OK);
    }
}
