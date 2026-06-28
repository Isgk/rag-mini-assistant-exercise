package service;

import model.Document;
import java.util.List;

public class PromptBuilder {

    public String buildPrompt(String question, List<Document> retrievedChunks) {
        StringBuilder prompt = new StringBuilder();

        prompt.append("Answer the question using ONLY the context below.\n");
        prompt.append("If the answer does not appear in the context, say: I don't know.\n\n");
        prompt.append("Context:\n");

        // TODO 5:
        // Add all retrieved chunks to the prompt.
        // For each chunk, include its title and content.
        // Example format:
        // [Title]
        // content

        prompt.append("\nQuestion: ").append(question).append("\n");
        prompt.append("Answer:");

        return prompt.toString();
    }
}
