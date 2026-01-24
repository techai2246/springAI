package com.techai.ai.learning.service;

import io.micrometer.common.util.StringUtils;
import lombok.AllArgsConstructor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class AiService {
    private final ChatModel chatModel;

    private final ChatModel openAiChatModel;

    public AiService(@Qualifier("ollamaChatModel") ChatModel chatModel, @Qualifier("openAiChatModel") ChatModel openAiChatModel) {
        this.chatModel = chatModel;
        this.openAiChatModel = openAiChatModel;
    }

    public String generateResponse(String model, String prompt) {
        if(StringUtils.isNotBlank(model) && model.equalsIgnoreCase("openai")) {
            return openAiChatModel.call(prompt);
        }
        return chatModel.call(prompt);
    }


}
