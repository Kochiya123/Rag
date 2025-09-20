package com.example.Rag;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import dev.langchain4j.data.segment.TextSegment;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.model.embedding.EmbeddingModel;

public class RagConfig {
    @Value("${openai.api.key}")
    private String openAiApiKey;

    @Bean
    public DocumentLoader documentLoader() {
        return new DocumentLoader();
    }

    @Bean
    public EmbeddingService embeddingService() {
        return new EmbeddingService(openAiApiKey);
    }

    @Bean
    public VectorStore vectorStore(EmbeddingService embeddingService) {
        return new VectorStore(embeddingService.getEmbeddingModel());
    }

    @Bean
    public LanguageModelService languageModelService() {
        return new LanguageModelService(openAiApiKey);
    }

    @Bean
    public RagChain ragChain(ChatLanguageModel chatLanguageModel,
                             EmbeddingModel embeddingModel,
                             EmbeddingStore<TextSegment> embeddingStore) {
        return new RagChain(chatLanguageModel, embeddingModel, embeddingStore);
    }
}
