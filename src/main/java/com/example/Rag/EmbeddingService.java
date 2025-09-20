package com.example.Rag;

import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.openai.OpenAiEmbeddingModel;

public class EmbeddingService {
    
    private final EmbeddingModel embeddingModel;

    public EmbeddingService(String OpenAiApiKey){
        this.embeddingModel = OpenAiEmbeddingModel.builder()
                                            .apiKey(OpenAiApiKey)
                                            .build();
    }

    public EmbeddingModel getEmbeddingModel(){
        return embeddingModel;
    }
}
