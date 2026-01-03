package com.techai.ai.spring_ai_first.controller;

import com.techai.ai.spring_ai_first.model.Request;
import com.techai.ai.spring_ai_first.service.AiService;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AiController {
    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/ai-response")
    public ResponseEntity<String> getAiResponse(@RequestBody Request request) {
        if(null != aiService.generateResponse(request.getPrompt()) && StringUtils.hasText(request.getPrompt())) {;
            String response = aiService.generateResponse(request.getPrompt());
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body("Invalid prompt or no response generated.");
        }
    }
}
