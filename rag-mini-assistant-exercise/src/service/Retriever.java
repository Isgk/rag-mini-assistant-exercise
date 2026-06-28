package service;

import model.Document;
import util.DocumentScore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Retriever {

    public List<Document> retrieve(String question, List<Document> chunks, int topK) {
        List<DocumentScore> scores = new ArrayList<>();

        for (Document chunk : chunks) {
            double keywordScore = keywordScore(question, chunk.getContent());
            double vectorScore = fakeVectorSimilarity(question, chunk.getContent());

            // TODO 2:
            // Calculate hybridScore using this formula:
            // hybridScore = 0.6 * vectorScore + 0.4 * keywordScore
            double hybridScore = 0;

            scores.add(new DocumentScore(chunk, hybridScore));
        }

        scores.sort((a, b) -> Double.compare(b.getScore(), a.getScore()));

        List<Document> results = new ArrayList<>();

        // TODO 3:
        // Add only the topK highest-scoring documents to results.
        // Make sure not to crash if there are fewer than topK chunks.

        return results;
    }

    private double keywordScore(String question, String text) {
        String[] words = question.toLowerCase().split("\\s+");
        String lowerText = text.toLowerCase();

        int matches = 0;

        // TODO 4:
        // Count how many words from the question appear inside the text.
        // For each matching word, increase matches by 1.

        if (words.length == 0) {
            return 0;
        }

        return (double) matches / words.length;
    }

    private double fakeVectorSimilarity(String question, String text) {
        Set<String> questionWords = new HashSet<>(Arrays.asList(question.toLowerCase().split("\\s+")));
        Set<String> textWords = new HashSet<>(Arrays.asList(text.toLowerCase().split("\\s+")));

        Set<String> intersection = new HashSet<>(questionWords);
        intersection.retainAll(textWords);

        Set<String> union = new HashSet<>(questionWords);
        union.addAll(textWords);

        if (union.isEmpty()) {
            return 0;
        }

        return (double) intersection.size() / union.size();
    }
}
