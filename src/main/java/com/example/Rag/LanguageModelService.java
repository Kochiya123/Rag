package com.example.Rag;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;


public class LanguageModelService {
    private final ChatLanguageModel chatLanguageModel;

    public LanguageModelService(String openAiApiKey) {
        this.chatLanguageModel = OpenAiChatModel.builder()
                .apiKey(openAiApiKey)
                .build();
    }

    public ChatLanguageModel getChatLanguageModel() {
        return chatLanguageModel;
    }
}
