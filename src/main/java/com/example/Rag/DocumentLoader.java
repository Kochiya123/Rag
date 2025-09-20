package com.example.Rag;

import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.loader.FileSystemDocumentLoader;

import java.nio.file.Path;
import java.util.List;

public class DocumentLoader {
    public List<Document> loadDocuments(String dirPath){
        return FileSystemDocumentLoader.loadDocuments(Path.of(dirPath));
    }
}
