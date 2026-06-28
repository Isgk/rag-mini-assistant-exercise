package service;

import model.Document;
import java.util.ArrayList;
import java.util.List;

public class RagService {
    private final List<Document> documents;
    private List<Document> chunks;
    private final Chunker chunker;
    private final Retriever retriever;
    private final PromptBuilder promptBuilder;

    public RagService() {
        this.documents = loadDocuments();
        this.chunker = new Chunker();
        this.retriever = new Retriever();
        this.promptBuilder = new PromptBuilder();

        // TODO 6:
        // Use chunker to split the documents.
        // Use chunkSize = 250 and overlap = 50.
        this.chunks = new ArrayList<>();
    }

    public String ask(String question) {
        // TODO 7:
        // 1. Retrieve the top 3 relevant chunks.
        // 2. Build an augmented prompt using PromptBuilder.
        // 3. Return generateAnswer(prompt).

        return "";
    }

    private String generateAnswer(String prompt) {
        // In a real RAG system, this prompt would be sent to an LLM.
        // In this exercise, we simulate generation by returning the augmented prompt.
        return prompt;
    }

    private List<Document> loadDocuments() {
        List<Document> docs = new ArrayList<>();

        docs.add(new Document(
                "1",
                "RAG Definition",
                "RAG stands for Retrieval-Augmented Generation. It combines information retrieval with text generation. The system first retrieves relevant documents and then uses them as context for generating an answer."
        ));

        docs.add(new Document(
                "2",
                "Chunking",
                "Chunking is the process of splitting long documents into smaller text parts. Overlap between chunks helps preserve context and prevents cutting important information in the middle."
        ));

        docs.add(new Document(
                "3",
                "Hybrid Search",
                "Hybrid search combines vector search and keyword search. Vector search understands semantic meaning, while keyword search is useful for exact words, IDs, product codes, and specific terms."
        ));

        docs.add(new Document(
                "4",
                "RAG Advantages",
                "RAG reduces hallucinations because the model answers using real documents. It also allows systems to use updated private knowledge without retraining the language model."
        ));

        docs.add(new Document(
                "5",
                "RAG Limitations",
                "If retrieval fails to find the correct documents, the generated answer may be wrong. RAG also requires maintaining documents, embeddings, and the vector database."
        ));

        return docs;
    }
}
