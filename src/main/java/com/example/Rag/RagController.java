package com.example.Rag;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RagController {
    private final RagChain ragChain;
    private final DocumentLoader documentLoader;
    private final VectorStore vectorStore;

    public RagController(RagChain ragChain, DocumentLoader documentLoader, VectorStore vectorStore) {
        this.ragChain = ragChain;
        this.documentLoader = documentLoader;
        this.vectorStore = vectorStore;
    }

    @PostMapping("/load-documents")
    public String loadDocuments(@RequestBody String directoryPath) {
        var documents = documentLoader.loadDocuments(directoryPath);
        vectorStore.addDocuments(documents);
        return "Documents loaded successfully";
    }

    @PostMapping("/ask")
    public String ask(@RequestBody String question) {
        return ragChain.ask(question);
    }
}
