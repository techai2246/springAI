package com.techai.ai.spring_ai_first.service;

import lombok.AllArgsConstructor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AiService {
    private ChatModel chatModel;

    public String generateResponse(String prompt) {
        return chatModel.call(prompt);
    }


}
