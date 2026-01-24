package com.techai.ai.learning.controller;

import com.techai.ai.learning.model.Request;
import com.techai.ai.learning.service.AiService;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AiController {
    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/ai-response")
    public ResponseEntity<String> getAiResponse(@RequestBody Request request, @RequestParam String model) {
        if(null != aiService.generateResponse(model, request.getPrompt()) && StringUtils.hasText(request.getPrompt())) {;
            String response = aiService.generateResponse(model, request.getPrompt());
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body("Invalid prompt or no response generated.");
        }
    }
}
