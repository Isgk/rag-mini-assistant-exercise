package util;

import model.Document;

public class DocumentScore {
    private final Document document;
    private final double score;

    public DocumentScore(Document document, double score) {
        this.document = document;
        this.score = score;
    }

    public Document getDocument() {
        return document;
    }

    public double getScore() {
        return score;
    }
}
